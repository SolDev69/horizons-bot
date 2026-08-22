package dev.solcraft.horizonsmodding.bot;

import net.dv8tion.jda.api.entities.Member;

public record HorizonsMember(Member member) implements AutoCloseable {
    @Override
    public void close() throws Exception {}
}
