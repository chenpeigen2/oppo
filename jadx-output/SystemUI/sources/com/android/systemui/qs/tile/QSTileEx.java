package com.android.systemui.qs.tile;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Handler;
import android.os.Message;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.external.CustomTile;
import java.util.function.Supplier;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSTileEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final boolean isValidUiState(Object obj) {
            return (obj == null || obj == UiState.ERROR) ? false : true;
        }

        public final UiState mapToUiState(boolean z) {
            return z ? UiState.ON : UiState.OFF;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Provider {
        QSTileEx get(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class QSTileExProvider implements Provider {
        @Override // com.android.systemui.qs.tile.QSTileEx.Provider
        public QSTileEx get(String str) {
            return Default.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UiState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UiState[] $VALUES;
        public static final UiState ERROR;
        public static final UiState OFF;
        public static final UiState ON;

        static {
            UiState uiState = new UiState("ON", 0);
            ON = uiState;
            UiState uiState2 = new UiState("OFF", 1);
            OFF = uiState2;
            UiState uiState3 = new UiState("ERROR", 2);
            ERROR = uiState3;
            UiState[] uiStateArr = {uiState, uiState2, uiState3};
            $VALUES = uiStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uiStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UiState valueOf(String str) {
            return (UiState) Enum.valueOf(UiState.class, str);
        }

        public static UiState[] values() {
            return (UiState[]) $VALUES.clone();
        }
    }

    static boolean isValidUiState(Object obj) {
        return Companion.isValidUiState(obj);
    }

    static UiState mapToUiState(boolean z) {
        return Companion.mapToUiState(z);
    }

    default Supplier<QSTile.Icon> buildTileIconSupplier(Icon icon, Icon icon2, CustomTile customTile) {
        return null;
    }

    default void handleSetListening(QSTile qSTile, boolean z, Handler handler) {
    }

    default boolean isDisableVolumeMute$1() {
        return false;
    }

    default void onClick() {
    }

    default void onDetailToggle(QSTile qSTile, Object obj, Handler handler) {
        qSTile.handleUserOperation(obj);
    }

    default void onFwStateChanged(QSTile qSTile, Object obj, Handler handler) {
        qSTile.refreshState();
    }

    default boolean onInterceptTileMessage(QSTile qSTile, Message message, Handler handler) {
        return false;
    }

    default void onLongClick() {
    }

    default void onSecondaryClick() {
    }

    default void postHandleUpdateState(QSTile qSTile, QSTile.State state, Handler handler) {
    }

    default void postStartActivityDismissingKeyguard(Expandable expandable, PendingIntent pendingIntent, boolean z) {
    }

    default void postStartActivityDismissingKeyguard(Expandable expandable, Intent intent, boolean z) {
    }

    default void preHandleUpdateSate(QSTile qSTile, QSTile.State state) {
    }

    default Drawable tintDrawable(Drawable drawable, int i, ComponentName componentName) {
        return drawable;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Default implements QSTileEx {
        public static final Default INSTANCE = new Default();

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ Supplier buildTileIconSupplier(Icon icon, Icon icon2, CustomTile customTile) {
            return super.buildTileIconSupplier(icon, icon2, customTile);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void handleSetListening(QSTile qSTile, boolean z, Handler handler) {
            super.handleSetListening(qSTile, z, handler);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void onDetailToggle(QSTile qSTile, Object obj, Handler handler) {
            super.onDetailToggle(qSTile, obj, handler);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void onFwStateChanged(QSTile qSTile, Object obj, Handler handler) {
            super.onFwStateChanged(qSTile, obj, handler);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ boolean onInterceptTileMessage(QSTile qSTile, Message message, Handler handler) {
            return super.onInterceptTileMessage(qSTile, message, handler);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void postHandleUpdateState(QSTile qSTile, QSTile.State state, Handler handler) {
            super.postHandleUpdateState(qSTile, state, handler);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void postStartActivityDismissingKeyguard(Expandable expandable, PendingIntent pendingIntent, boolean z) {
            super.postStartActivityDismissingKeyguard(expandable, pendingIntent, z);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void preHandleUpdateSate(QSTile qSTile, QSTile.State state) {
            super.preHandleUpdateSate(qSTile, state);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ Drawable tintDrawable(Drawable drawable, int i, ComponentName componentName) {
            return super.tintDrawable(drawable, i, componentName);
        }

        @Override // com.android.systemui.qs.tile.QSTileEx
        public /* bridge */ /* synthetic */ void postStartActivityDismissingKeyguard(Expandable expandable, Intent intent, boolean z) {
            super.postStartActivityDismissingKeyguard(expandable, intent, z);
        }
    }
}
