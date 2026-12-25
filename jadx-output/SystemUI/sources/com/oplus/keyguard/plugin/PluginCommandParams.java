package com.oplus.keyguard.plugin;

import android.os.Bundle;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PluginCommandParams {
    private Bundle args;
    private final String command;
    public boolean isSendFinished;

    public PluginCommandParams(String str) {
        this.command = str;
    }

    public final String component1() {
        return this.command;
    }

    public final PluginCommandParams copy(String str) {
        return new PluginCommandParams(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PluginCommandParams) && Intrinsics.areEqual(this.command, ((PluginCommandParams) obj).command);
    }

    public final Bundle getArgs() {
        return this.args;
    }

    public final String getCommand() {
        return this.command;
    }

    public final int hashCode() {
        return this.command.hashCode();
    }

    public final void setArgs(Bundle bundle) {
        this.args = bundle;
    }

    public final void setSendFinished(boolean z) {
        this.isSendFinished = z;
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("PluginCommandParams(command=", this.command, ")");
    }
}
