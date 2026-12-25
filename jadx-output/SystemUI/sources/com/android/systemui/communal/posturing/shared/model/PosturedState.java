package com.android.systemui.communal.posturing.shared.model;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PosturedState extends Diffable {
    public static final String COL_POSTURED_STATE = "posturedState";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String COL_POSTURED_STATE = "posturedState";
    }

    boolean getInOrientation();

    boolean isStationary();

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(PosturedState posturedState, TableRowLogger tableRowLogger) {
        if (Intrinsics.areEqual(posturedState, this)) {
            return;
        }
        tableRowLogger.logChange("posturedState", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    /* bridge */ /* synthetic */ default void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MayBePostured implements PosturedState {
        public final boolean inOrientation;
        public final boolean isStationary;

        public MayBePostured(boolean z, boolean z2) {
            this.isStationary = z;
            this.inOrientation = z2;
        }

        public final MayBePostured copy(boolean z, boolean z2) {
            return new MayBePostured(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MayBePostured)) {
                return false;
            }
            MayBePostured mayBePostured = (MayBePostured) obj;
            return this.isStationary == mayBePostured.isStationary && this.inOrientation == mayBePostured.inOrientation;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public boolean getInOrientation() {
            return this.inOrientation;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.inOrientation) + (Boolean.hashCode(this.isStationary) * 31);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return this.isStationary;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public /* bridge */ /* synthetic */ void logDiffs(PosturedState posturedState, TableRowLogger tableRowLogger) {
            super.logDiffs(posturedState, tableRowLogger);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("MayBePostured(isStationary=", ", inOrientation=", ")", this.isStationary, this.inOrientation);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NotPostured implements PosturedState {
        public final boolean inOrientation;
        public final boolean isStationary;

        public NotPostured(boolean z, boolean z2) {
            this.isStationary = z;
            this.inOrientation = z2;
        }

        public final NotPostured copy(boolean z, boolean z2) {
            return new NotPostured(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotPostured)) {
                return false;
            }
            NotPostured notPostured = (NotPostured) obj;
            return this.isStationary == notPostured.isStationary && this.inOrientation == notPostured.inOrientation;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public boolean getInOrientation() {
            return this.inOrientation;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.inOrientation) + (Boolean.hashCode(this.isStationary) * 31);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return this.isStationary;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public /* bridge */ /* synthetic */ void logDiffs(PosturedState posturedState, TableRowLogger tableRowLogger) {
            super.logDiffs(posturedState, tableRowLogger);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("NotPostured(isStationary=", ", inOrientation=", ")", this.isStationary, this.inOrientation);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Postured implements PosturedState {
        public static final Postured INSTANCE = new Postured();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Postured);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public boolean getInOrientation() {
            return true;
        }

        public final int hashCode() {
            return -1679620293;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return true;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public /* bridge */ /* synthetic */ void logDiffs(PosturedState posturedState, TableRowLogger tableRowLogger) {
            super.logDiffs(posturedState, tableRowLogger);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Postured";
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unknown implements PosturedState {
        public static final Unknown INSTANCE = new Unknown();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public boolean getInOrientation() {
            return false;
        }

        public final int hashCode() {
            return 52168139;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return false;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public /* bridge */ /* synthetic */ void logDiffs(PosturedState posturedState, TableRowLogger tableRowLogger) {
            super.logDiffs(posturedState, tableRowLogger);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return "Unknown";
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }
}
