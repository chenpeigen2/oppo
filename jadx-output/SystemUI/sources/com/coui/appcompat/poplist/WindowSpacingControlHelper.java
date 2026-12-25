package com.coui.appcompat.poplist;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpHandler;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowSpacingControlHelper {
    public static final Companion Companion = new Companion();
    private final String TAG = "WindowSpacingControlHelper";
    private Map<AnchorViewTypeEnum, Integer> marginMap = new HashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AnchorViewTypeEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorViewTypeEnum[] $VALUES;
        public static final AnchorViewTypeEnum BOTTOM;
        public static final AnchorViewTypeEnum END;
        public static final AnchorViewTypeEnum NAVIGATION;
        public static final AnchorViewTypeEnum NORMAL;
        public static final AnchorViewTypeEnum START;
        public static final AnchorViewTypeEnum TOOLBAR;
        public static final AnchorViewTypeEnum TOP;

        static {
            AnchorViewTypeEnum anchorViewTypeEnum = new AnchorViewTypeEnum(DumpHandler.PRIORITY_ARG_NORMAL, 0);
            NORMAL = anchorViewTypeEnum;
            AnchorViewTypeEnum anchorViewTypeEnum2 = new AnchorViewTypeEnum("TOOLBAR", 1);
            TOOLBAR = anchorViewTypeEnum2;
            AnchorViewTypeEnum anchorViewTypeEnum3 = new AnchorViewTypeEnum("NAVIGATION", 2);
            NAVIGATION = anchorViewTypeEnum3;
            AnchorViewTypeEnum anchorViewTypeEnum4 = new AnchorViewTypeEnum("START", 3);
            START = anchorViewTypeEnum4;
            AnchorViewTypeEnum anchorViewTypeEnum5 = new AnchorViewTypeEnum("END", 4);
            END = anchorViewTypeEnum5;
            AnchorViewTypeEnum anchorViewTypeEnum6 = new AnchorViewTypeEnum("TOP", 5);
            TOP = anchorViewTypeEnum6;
            AnchorViewTypeEnum anchorViewTypeEnum7 = new AnchorViewTypeEnum("BOTTOM", 6);
            BOTTOM = anchorViewTypeEnum7;
            AnchorViewTypeEnum[] anchorViewTypeEnumArr = {anchorViewTypeEnum, anchorViewTypeEnum2, anchorViewTypeEnum3, anchorViewTypeEnum4, anchorViewTypeEnum5, anchorViewTypeEnum6, anchorViewTypeEnum7};
            $VALUES = anchorViewTypeEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorViewTypeEnumArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AnchorViewTypeEnum valueOf(String str) {
            return (AnchorViewTypeEnum) Enum.valueOf(AnchorViewTypeEnum.class, str);
        }

        public static AnchorViewTypeEnum[] values() {
            return (AnchorViewTypeEnum[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static /* synthetic */ void getORIENTATION_VERTICAL_BOTTOM$annotations() {
        }

        public static /* synthetic */ void getORIENTATION_VERTICAL_TOP$annotations() {
        }

        public final int getORIENTATION_VERTICAL_BOTTOM() {
            return 2;
        }

        public final int getORIENTATION_VERTICAL_TOP() {
            return 1;
        }
    }

    public static final int getORIENTATION_VERTICAL_BOTTOM() {
        return Companion.getORIENTATION_VERTICAL_BOTTOM();
    }

    public static final int getORIENTATION_VERTICAL_TOP() {
        return Companion.getORIENTATION_VERTICAL_TOP();
    }

    public final void addAnchorViewSpacingMap(int i, AnchorViewTypeEnum anchorViewTypeEnum) {
        Map<AnchorViewTypeEnum, Integer> map = this.marginMap;
        if (map != null) {
            map.put(anchorViewTypeEnum, Integer.valueOf(i));
        }
    }

    public final boolean checkInMarginMap(AnchorViewTypeEnum anchorViewTypeEnum) {
        if (this.marginMap.isEmpty()) {
            return false;
        }
        Iterator<AnchorViewTypeEnum> it = this.marginMap.keySet().iterator();
        while (it.hasNext()) {
            if (it.next() == anchorViewTypeEnum) {
                return true;
            }
        }
        return false;
    }

    public final View getAnchorViewParentView(View view, AnchorViewTypeEnum anchorViewTypeEnum) {
        while (true) {
            int iOrdinal = anchorViewTypeEnum.ordinal();
            if (iOrdinal != 1 ? iOrdinal != 2 ? false : view instanceof BottomNavigationView : view instanceof Toolbar) {
                return view;
            }
            if (!(view.getParent() instanceof View)) {
                Log.e(WindowSpacingControlHelper.class.getName(), "getAnchorViewParentView  tempView ".concat(view.getClass().getName()));
                return view;
            }
            view = (View) view.getParent();
        }
    }

    public final int getAnchorViewSpacing(View view, AnchorViewTypeEnum anchorViewTypeEnum) {
        Integer numValueOf;
        if (!this.marginMap.isEmpty() && this.marginMap.get(anchorViewTypeEnum) != null) {
            Integer num = this.marginMap.get(anchorViewTypeEnum);
            View view2 = view;
            while (true) {
                if (view2 != null) {
                    int iOrdinal = anchorViewTypeEnum.ordinal();
                    if (iOrdinal != 1 ? iOrdinal != 2 ? false : view2 instanceof BottomNavigationView : view2 instanceof Toolbar) {
                        int[] iArr = new int[2];
                        view.getLocationInWindow(iArr);
                        int[] iArr2 = new int[2];
                        view2.getLocationInWindow(iArr2);
                        if (num != null) {
                            int iIntValue = num.intValue();
                            int orientationValue = getOrientationValue(anchorViewTypeEnum);
                            numValueOf = Integer.valueOf(iIntValue + (orientationValue == 1 ? iArr2[1] - iArr[1] : orientationValue == 2 ? (view2.getHeight() + iArr2[1]) - (view.getHeight() + iArr[1]) : 0));
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            return numValueOf.intValue();
                        }
                    } else if (view2.getParent() instanceof View) {
                        view2 = (View) view2.getParent();
                    } else {
                        Log.e(WindowSpacingControlHelper.class.getName(), "getToolbarViewSpacing  tempView ".concat(view2.getClass().getName()));
                        if (num != null) {
                            return num.intValue();
                        }
                    }
                } else if (num != null) {
                    return num.intValue();
                }
            }
        }
        return 0;
    }

    public final AnchorViewTypeEnum getAnchorViewTypeEnum(View view) {
        while (!(view instanceof Toolbar)) {
            if (view instanceof BottomNavigationView) {
                return AnchorViewTypeEnum.NAVIGATION;
            }
            if (!(view.getParent() instanceof View)) {
                Log.e(WindowSpacingControlHelper.class.getName(), "getAnchorViewTypeEnum  tempView ".concat(view.getClass().getName()));
                return AnchorViewTypeEnum.NORMAL;
            }
            view = (View) view.getParent();
        }
        return AnchorViewTypeEnum.TOOLBAR;
    }

    public final Map<AnchorViewTypeEnum, Integer> getMarginMap() {
        return this.marginMap;
    }

    public final int getOrientationValue(AnchorViewTypeEnum anchorViewTypeEnum) {
        return anchorViewTypeEnum.ordinal() != 1 ? 1 : 2;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final boolean isUtilMapInit() {
        return !this.marginMap.isEmpty();
    }

    public final void setMarginMap(Map<AnchorViewTypeEnum, Integer> map) {
        this.marginMap = map;
    }

    @SuppressLint({"LongLogTag"})
    public final void setOriginCenterPoint(int[] iArr, int[] iArr2, View view) {
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            Log.e(this.TAG, "setOriginCenterPoint anchorView.width <= 0 or anchorView.height <= 0");
            iArr2[0] = (int) view.getPivotX();
            iArr2[1] = (int) view.getPivotY();
        }
        float pivotX = view.getPivotX() / view.getWidth();
        float pivotY = view.getPivotY() / view.getHeight();
        float fM$1 = Cam$$ExternalSyntheticOutline0.m$1(view.getScaleX(), view.getWidth(), 2.0f, iArr[0]);
        float fM$12 = Cam$$ExternalSyntheticOutline0.m$1(view.getScaleY(), view.getHeight(), 2.0f, iArr[1]);
        iArr2[0] = Math.round(((view.getScaleX() - 1.0f) * (pivotX - 0.5f) * view.getWidth()) + fM$1);
        iArr2[1] = Math.round(((view.getScaleY() - 1.0f) * (pivotY - 0.5f) * view.getHeight()) + fM$12);
    }

    public final int getAnchorViewSpacing(AnchorViewTypeEnum anchorViewTypeEnum) {
        Integer num;
        if (this.marginMap.isEmpty() || this.marginMap.get(anchorViewTypeEnum) == null || (num = this.marginMap.get(anchorViewTypeEnum)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
