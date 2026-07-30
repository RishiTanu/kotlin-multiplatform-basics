package di

import dependencies.DBClient
import dependencies.MyViewModel
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val plateformModule =  module{
    singleOf(::DBClient)
   // viewModelOf(::MyViewModel)
}