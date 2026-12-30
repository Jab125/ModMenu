package com.terraformersmc.modmenu.mixin;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.commands.suggestions.SuggestionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SuggestionBox.class)
public interface AccessorSuggestionBox {
    @Invoker("<init>")
    static SuggestionBox modmenu$createSuggestionBox(final CommandDispatcher<?/*SuggestionContext*/> dispatcher) {
        throw new UnsupportedOperationException();
    }

    @Mixin(SuggestionBox.Result.class)
    interface AccessorResult {
        @Invoker("<init>")
        static SuggestionBox.Result modmenu$createResult(SuggestionBox box, final ParseResults<?/*SuggestionContext*/> parseResults) {
            throw new UnsupportedOperationException();
        }
    }
}
