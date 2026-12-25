package com.android.systemui.authentication.shared.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AuthenticationMethodModel implements Diffable {
    public final boolean isSecure;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Biometric extends AuthenticationMethodModel {
        public static final Biometric INSTANCE = new Biometric(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Biometric);
        }

        public final int hashCode() {
            return 351775715;
        }

        @Override // com.android.systemui.authentication.shared.model.AuthenticationMethodModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Biometric";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None extends AuthenticationMethodModel {
        public static final None INSTANCE = new None(false);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return -42893011;
        }

        @Override // com.android.systemui.authentication.shared.model.AuthenticationMethodModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "None";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Password extends AuthenticationMethodModel {
        public static final Password INSTANCE = new Password(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Password);
        }

        public final int hashCode() {
            return -302806512;
        }

        @Override // com.android.systemui.authentication.shared.model.AuthenticationMethodModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Password";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Pattern extends AuthenticationMethodModel {
        public static final Pattern INSTANCE = new Pattern(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Pattern);
        }

        public final int hashCode() {
            return -840115845;
        }

        @Override // com.android.systemui.authentication.shared.model.AuthenticationMethodModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Pattern";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Pin extends AuthenticationMethodModel {
        public static final Pin INSTANCE = new Pin(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Pin);
        }

        public final int hashCode() {
            return 829902080;
        }

        @Override // com.android.systemui.authentication.shared.model.AuthenticationMethodModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Pin";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Sim extends AuthenticationMethodModel {
        public static final Sim INSTANCE = new Sim(true);

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Sim);
        }

        public final int hashCode() {
            return 829904962;
        }

        @Override // com.android.systemui.authentication.shared.model.AuthenticationMethodModel, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Sim";
        }
    }

    public AuthenticationMethodModel(boolean z) {
        this.isSecure = z;
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(AuthenticationMethodModel authenticationMethodModel, TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("authenticationMethod", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }
}
