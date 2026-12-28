/*
 * Designed and developed by 2024 mshdabiola (lawal abiola)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.mshdabiola.database.di


import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.web.WebWorkerSQLiteDriver
import com.mshdabiola.database.KmtDatabase
import com.mshdabiola.database.util.Constant.DATABASE_NAME
import org.koin.core.module.Module
import org.koin.dsl.module
import org.w3c.dom.Worker


actual val databaseModule: Module
    get() =
        module {
            single {
                getDatabaseBuilder().build()
            }
            includes(daoModules)
        }

//fun getDatabaseBuilder(): RoomDatabase.Builder<KmtDatabase> =
//    Room.databaseBuilder<KmtDatabase>(DATABASE_NAME)
//        .setDriver(WebWorkerSQLiteDriver(Worker("sqlite-worker.js")))
//        .setQueryCoroutineContext(Dispatchers.Default)

fun getDatabaseBuilder(): RoomDatabase.Builder<KmtDatabase> =
    Room.databaseBuilder<KmtDatabase>(name = DATABASE_NAME)
        .setDriver(WebWorkerSQLiteDriver(createSQLiteWorker()))
        .fallbackToDestructiveMigration(true)


// Webpack recognises `new Worker(new URL(...))` and bundles the worker,
// which allows the worker.js to use ES module `import` syntax.
@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("() => new Worker(new URL('sqlite-wasm-worker/worker.js', import.meta.url), { type: 'module' })")
private external fun createSQLiteWorker(): Worker
