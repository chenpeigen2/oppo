package com.android.systemui.statusbar.commandline;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ArgParseError extends Exception {
    private final String message;

    public ArgParseError(String str) {
        super(str);
        this.message = str;
    }

    public final String component1() {
        return this.message;
    }

    public final ArgParseError copy(String str) {
        return new ArgParseError(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ArgParseError) && Intrinsics.areEqual(this.message, ((ArgParseError) obj).message);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final int hashCode() {
        return this.message.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ArgParseError(message=", this.message, ")");
    }
}
