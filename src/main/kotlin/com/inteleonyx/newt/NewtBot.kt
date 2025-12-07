package com.inteleonyx.newt

import net.dv8tion.jda.api.entities.Activity
import net.dv8tion.jda.api.requests.GatewayIntent
import net.dv8tion.jda.api.sharding.DefaultShardManagerBuilder

class NewtBot {
    companion object {
        private val newtClient = DefaultShardManagerBuilder.createDefault("")
            .setActivity(Activity.customStatus("💻 Beta"))
            .enableIntents(
                GatewayIntent.GUILD_MEMBERS,
                GatewayIntent.GUILD_PRESENCES,
                GatewayIntent.GUILD_MESSAGES,
                GatewayIntent.MESSAGE_CONTENT,
                GatewayIntent.DIRECT_MESSAGES,
                GatewayIntent.SCHEDULED_EVENTS
            )
            .addEventListeners()
            .build()

        @JvmStatic
        fun main(args: Array<String>) {
            newtClient.run {}
        }
    }
}