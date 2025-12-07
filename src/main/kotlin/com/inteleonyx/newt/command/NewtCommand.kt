package com.inteleonyx.newt.command

import net.dv8tion.jda.api.Permission
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent
import net.dv8tion.jda.api.hooks.ListenerAdapter

abstract class NewtCommand(
    val label: String,
    val permission: Permission,
    val onlyOwner: Boolean = false,
    val onlyVIP: Boolean = false,
) : ListenerAdapter() {
    open fun run(event: SlashCommandInteractionEvent) {
        if (event.member?.hasPermission(permission) == false) return
        if (onlyOwner == true) {

        }
    }
}