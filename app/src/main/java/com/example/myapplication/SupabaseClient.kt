package com.example.myapplication

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://ucqwnahmhbcndowbecze.supabase.co",
        supabaseKey = "sb_publishable_G_aLyGu3pbxQc2qeKxnNkw_FjIcLphy"
    ) {
        install(Auth)
        install(Postgrest)
    }
}