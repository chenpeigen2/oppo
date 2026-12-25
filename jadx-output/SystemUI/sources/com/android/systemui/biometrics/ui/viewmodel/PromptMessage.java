package com.android.systemui.biometrics.ui.viewmodel;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PromptMessage {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements PromptMessage {
        public static final Empty INSTANCE = new Empty();

        @Override // com.android.systemui.biometrics.ui.viewmodel.PromptMessage
        public /* bridge */ /* synthetic */ String getMessage() {
            return super.getMessage();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Error implements PromptMessage {
        private final String errorMessage;

        public Error(String str) {
            this.errorMessage = str;
        }

        public final String component1() {
            return this.errorMessage;
        }

        public final Error copy(String str) {
            return new Error(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.errorMessage, ((Error) obj).errorMessage);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Override // com.android.systemui.biometrics.ui.viewmodel.PromptMessage
        public /* bridge */ /* synthetic */ String getMessage() {
            return super.getMessage();
        }

        public final int hashCode() {
            return this.errorMessage.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Error(errorMessage=", this.errorMessage, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Help implements PromptMessage {
        private final String helpMessage;

        public Help(String str) {
            this.helpMessage = str;
        }

        public final String component1() {
            return this.helpMessage;
        }

        public final Help copy(String str) {
            return new Help(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Help) && Intrinsics.areEqual(this.helpMessage, ((Help) obj).helpMessage);
        }

        public final String getHelpMessage() {
            return this.helpMessage;
        }

        @Override // com.android.systemui.biometrics.ui.viewmodel.PromptMessage
        public /* bridge */ /* synthetic */ String getMessage() {
            return super.getMessage();
        }

        public final int hashCode() {
            return this.helpMessage.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Help(helpMessage=", this.helpMessage, ")");
        }
    }

    default String getMessage() {
        return this instanceof Error ? ((Error) this).getErrorMessage() : this instanceof Help ? ((Help) this).getHelpMessage() : "";
    }
}
