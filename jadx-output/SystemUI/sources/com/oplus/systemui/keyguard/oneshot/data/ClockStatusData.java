package com.oplus.systemui.keyguard.oneshot.data;

import android.os.Bundle;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Arrays;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockStatusData {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ClockStatusData";
    public int iconSizeUx;
    private Bundle keyguardBigClockPositionParams;
    private final Source source;
    private String styleDataInternal;
    public int uiState;
    private int[] uiStateClockPosition;
    public int clockSize = -1;
    public int unlockViewWidth = -1;
    public int unlockViewHeight = -1;
    public int unlockSpanY = -1;
    public int unlockRowNum = -1;
    public int unlockColumnNum = -1;
    public int unlockLauncherGridHeight = -1;
    public int unlockLauncherPaddingTop = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final boolean isValidUiStateClockPosition(int[] iArr) {
            if (iArr != null && iArr.length == 4) {
                int i = iArr[2] - iArr[0];
                int i2 = iArr[3] - iArr[1];
                if (i > 0 && i2 > 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source KEYGUARD;
        public static final Source LAUNCHER;

        static {
            Source source = new Source("KEYGUARD", 0);
            KEYGUARD = source;
            Source source2 = new Source("LAUNCHER", 1);
            LAUNCHER = source2;
            Source[] sourceArr = {source, source2};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }
    }

    public ClockStatusData(Source source) {
        this.source = source;
    }

    public final int getClockSize() {
        return this.clockSize;
    }

    public final int getIconSizeUx() {
        return this.iconSizeUx;
    }

    public final Bundle getKeyguardBigClockPositionParams() {
        return this.keyguardBigClockPositionParams;
    }

    public final Source getSource() {
        return this.source;
    }

    public final String getStyleData() {
        int iOrdinal = this.source.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return this.styleDataInternal;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        KeyguardStyleConfig keyguardStyleConfig = KeyguardStyleClockConfigRecord.INSTANCE.getKeyguardStyleConfig();
        if (keyguardStyleConfig != null) {
            return keyguardStyleConfig.getClockStyleConfig();
        }
        return null;
    }

    public final int getUiState() {
        return this.uiState;
    }

    public final int[] getUiStateClockPosition() {
        return this.uiStateClockPosition;
    }

    public final int getUnlockColumnNum() {
        return this.unlockColumnNum;
    }

    public final int getUnlockLauncherGridHeight() {
        return this.unlockLauncherGridHeight;
    }

    public final int getUnlockLauncherPaddingTop() {
        return this.unlockLauncherPaddingTop;
    }

    public final int getUnlockRowNum() {
        return this.unlockRowNum;
    }

    public final int getUnlockSpanY() {
        return this.unlockSpanY;
    }

    public final int getUnlockViewHeight() {
        return this.unlockViewHeight;
    }

    public final int getUnlockViewWidth() {
        return this.unlockViewWidth;
    }

    public final void setClockSize(int i) {
        this.clockSize = i;
    }

    public final void setIconSizeUx(int i) {
        this.iconSizeUx = i;
    }

    public final void setKeyguardBigClockPositionParams(Bundle bundle) {
        this.keyguardBigClockPositionParams = bundle;
    }

    public final void setStyleData(String str) {
        if (this.source == Source.LAUNCHER) {
            this.styleDataInternal = str;
        }
    }

    public final void setUiState(int i) {
        this.uiState = i;
    }

    public final void setUiStateClockPosition(int[] iArr) {
        this.uiStateClockPosition = iArr;
    }

    public final void setUnlockColumnNum(int i) {
        this.unlockColumnNum = i;
    }

    public final void setUnlockLauncherGridHeight(int i) {
        this.unlockLauncherGridHeight = i;
    }

    public final void setUnlockLauncherPaddingTop(int i) {
        this.unlockLauncherPaddingTop = i;
    }

    public final void setUnlockRowNum(int i) {
        this.unlockRowNum = i;
    }

    public final void setUnlockSpanY(int i) {
        this.unlockSpanY = i;
    }

    public final void setUnlockViewHeight(int i) {
        this.unlockViewHeight = i;
    }

    public final void setUnlockViewWidth(int i) {
        this.unlockViewWidth = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ClockStatusData(source = " + this.source);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.uiState, ", uiState = ", sb);
        sb.append(", clockSize = " + this.clockSize);
        sb.append(", styleData = " + getStyleData());
        sb.append(", uiStateClockPosition = " + this.uiStateClockPosition);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockViewWidth, ", unlockViewWidth = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockViewHeight, ", unlockViewHeight = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockSpanY, ", unlockSpanY = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockRowNum, ", unlockRowNum = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockColumnNum, ", unlockColumnNum = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockLauncherGridHeight, ", unlockLauncherGridHeight = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.unlockLauncherPaddingTop, ", unlockLauncherPaddingTop = ", sb);
        sb.append(", iconSizeUx = " + this.iconSizeUx);
        sb.append(")");
        return sb.toString();
    }

    public final void update(int i, int i2, Bundle bundle, String str) {
        this.uiState = i;
        this.clockSize = i2;
        this.keyguardBigClockPositionParams = bundle;
        if (str != null) {
            setStyleData(str);
        }
    }

    public final void updateFromBundle(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey(LauncherMessenger.KEY_UI_STATE)) {
                this.uiState = bundle.getInt(LauncherMessenger.KEY_UI_STATE);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_CLOCK_SIZE)) {
                this.clockSize = bundle.getInt(LauncherMessenger.KEY_CLOCK_SIZE);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_STYLE_DATA)) {
                setStyleData(bundle.getString(LauncherMessenger.KEY_STYLE_DATA));
            }
            if (bundle.containsKey(LauncherMessenger.KEY_UI_STATE_CLOCK_POSITION)) {
                int[] intArray = bundle.getIntArray(LauncherMessenger.KEY_UI_STATE_CLOCK_POSITION);
                if (intArray == null || !Companion.isValidUiStateClockPosition(intArray)) {
                    if (intArray != null) {
                        KgdLogUtil.w(TAG, MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(intArray.length, "updateFromBundle: invalid uiStateClockPosition, size=", ", values=", Arrays.toString(intArray), intArray.length == 4 ? TextFieldBuffer$$ExternalSyntheticOutline0.m(intArray[2] - intArray[0], intArray[3] - intArray[1], ", width=", ", height=") : ""));
                    }
                    this.uiStateClockPosition = null;
                    this.unlockViewWidth = -1;
                    this.unlockViewHeight = -1;
                } else {
                    this.uiStateClockPosition = intArray;
                    this.unlockViewWidth = intArray[2] - intArray[0];
                    this.unlockViewHeight = intArray[3] - intArray[1];
                }
            }
            if (bundle.containsKey(LauncherMessenger.KEY_UNLOCK_SPAN_Y)) {
                this.unlockSpanY = bundle.getInt(LauncherMessenger.KEY_UNLOCK_SPAN_Y);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_UNLOCK_ROW_NUM)) {
                this.unlockRowNum = bundle.getInt(LauncherMessenger.KEY_UNLOCK_ROW_NUM);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_UNLOCK_COLUMN_NUM)) {
                this.unlockColumnNum = bundle.getInt(LauncherMessenger.KEY_UNLOCK_COLUMN_NUM);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_UNLOCK_LAUNCHER_GRID_HEIGHT)) {
                this.unlockLauncherGridHeight = bundle.getInt(LauncherMessenger.KEY_UNLOCK_LAUNCHER_GRID_HEIGHT);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_UNLOCK_LAUNCHER_PADDING_TOP)) {
                this.unlockLauncherPaddingTop = bundle.getInt(LauncherMessenger.KEY_UNLOCK_LAUNCHER_PADDING_TOP);
            }
            if (bundle.containsKey(LauncherMessenger.KEY_ICON_SIZE_UX)) {
                this.iconSizeUx = bundle.getInt(LauncherMessenger.KEY_ICON_SIZE_UX);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                int i = this.uiState;
                int i2 = this.clockSize;
                String styleData = getStyleData();
                String string = Arrays.toString(this.uiStateClockPosition);
                int i3 = this.unlockViewWidth;
                int i4 = this.unlockViewHeight;
                int i5 = this.unlockSpanY;
                int i6 = this.unlockRowNum;
                int i7 = this.unlockColumnNum;
                int i8 = this.unlockLauncherGridHeight;
                int i9 = this.unlockLauncherPaddingTop;
                int i10 = this.iconSizeUx;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateFromBundle(), uiState = ", i, i2, ", clockSize = ", ", StyleData = ");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, styleData, ", uiStateClockPosition = ", string, ", unlockViewWidth = ");
                RectList$$ExternalSyntheticOutline0.m(i3, i4, ", unlockViewHeight = ", ", unlockSpanY = ", sbM);
                RectList$$ExternalSyntheticOutline0.m(i5, i6, ", unlockRowNum = ", ", unlockColumnNum = ", sbM);
                RectList$$ExternalSyntheticOutline0.m(i7, i8, ", unlockLauncherGridHeight = ", ", unlockLauncherPaddingTop = ", sbM);
                Log.d("SystemUi--Keyguard", NotificationPanelViewController$$ExternalSyntheticOutline0.m(i9, i10, ", iconSizeUx = ", "ClockStatusData-->", sbM));
            }
        }
    }

    public final void updateToBundle(Bundle bundle, boolean z, boolean z2) {
        if (bundle != null) {
            if (z) {
                bundle.putInt(LauncherMessenger.KEY_UI_STATE, this.uiState);
                bundle.putInt(LauncherMessenger.KEY_CLOCK_SIZE, this.clockSize);
                bundle.putBundle(LauncherMessenger.KEY_BIG_CLOCK_POSITION_PARAMS, this.keyguardBigClockPositionParams);
            }
            if (z2) {
                bundle.putString(LauncherMessenger.KEY_STYLE_DATA, getStyleData());
            }
        }
    }
}
