package com.coui.appcompat.grid;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.coui.appcompat.dialog.AppFeatureUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUIResponsiveUtils {
    private static final int AUTO_GRID_NUMBER = -1;
    private static final int CARD_LIST_FLAG = 2;
    private static boolean DEBUG = false;
    private static final int DEFAULT_COLUMNS_FOR_CHILD = 8;
    private static final int DEFAULT_COLUMNS_FOR_COMPAT = 4;
    private static final int DEFAULT_COLUMNS_FOR_EXPANDED = 8;
    private static final int DEFAULT_COLUMNS_FOR_MEDIUM = 6;
    private static final int DEFAULT_FLAG = 0;
    private static final int LARGE_PADDING = 0;
    private static final int LIST_FLAG = 1;
    private static final int MARGIN_LARGE_DP_IN_LARGE_SCREEN = 40;
    private static final int MARGIN_LARGE_DP_IN_NON_LARGE_SCREEN = 24;
    private static final int PADDING_COUNT = 2;
    private static final int PADDING_MODE = 0;
    private static final int REMEASURE_MODE = 1;
    private static final int SMALL_PADDING = 1;
    private static final String TAG = "COUIResponsiveUtils";
    private static int sCouiFoldType;
    private static final Rect sRect = new Rect();
    private static final Point sPoint = new Point();

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
        sCouiFoldType = -1;
    }

    public static void calculatePadding(ResponsiveUIModel responsiveUIModel, int i, int i2, boolean z, float[] fArr) {
        int iMargin = responsiveUIModel.margin();
        int iGutter = responsiveUIModel.gutter();
        int iColumnCount = responsiveUIModel.columnCount();
        int[] iArrColumnWidth = responsiveUIModel.columnWidth();
        int i3 = (iColumnCount - i) / 2;
        if (z) {
            iMargin -= i2;
        }
        float f = iMargin;
        fArr[1] = f;
        fArr[0] = f;
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[0] = fArr[0] + iArrColumnWidth[i4];
            fArr[1] = fArr[1] + iArrColumnWidth[(iColumnCount - i4) - 1];
        }
        float f2 = i3 * iGutter;
        fArr[0] = fArr[0] + f2;
        fArr[1] = fArr[1] + f2;
    }

    public static float calculateWidth(float f, float f2, int i, int i2, int i3, Context context) {
        MarginType marginType = i3 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        boolean z = i2 == 1 || i2 == 2;
        ResponsiveUIModel responsiveUIModelChooseMargin = new ResponsiveUIModel(context, (int) f, (int) f2).chooseMargin(marginType);
        int iMargin = responsiveUIModelChooseMargin.margin();
        int iColumnCount = responsiveUIModelChooseMargin.columnCount();
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("calculateWidth: responsiveUIProxy.columnCount() = ");
            sb.append(responsiveUIModelChooseMargin.columnCount());
            sb.append(" gridNumber = ");
            sb.append(i);
            sb.append(" screenSize = ");
            ChildHelper$$ExternalSyntheticOutline0.m(f, TAG, sb);
        }
        int defaultGridNumbers = i == -1 ? getDefaultGridNumbers(responsiveUIModelChooseMargin) : Math.min(i, iColumnCount);
        float fCalculateGridWidth = responsiveUIModelChooseMargin.calculateGridWidth(defaultGridNumbers);
        if (DEBUG) {
            StringBuilder sbM = KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(fCalculateGridWidth, defaultGridNumbers, "calculateWidth = ", " gridNumber = ", " getColumnsCount = ");
            sbM.append(responsiveUIModelChooseMargin.columnCount());
            sbM.append(" width = ");
            sbM.append(fCalculateGridWidth);
            sbM.append(" margin = ");
            IconProvider$$ExternalSyntheticOutline0.m(f, iMargin, " screenWidth = ", " columnWidth = ", sbM);
            sbM.append(Arrays.toString(responsiveUIModelChooseMargin.columnWidth()));
            sbM.append(" typeFlag = ");
            sbM.append(i2);
            sbM.append("isAddPadding = ");
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, sbM, z);
        }
        return fCalculateGridWidth + ((z ? z ? i2 == 1 ? context.getResources().getDimensionPixelOffset(R.dimen.grid_list_special_padding) : context.getResources().getDimensionPixelOffset(R.dimen.grid_card_special_padding) : 0 : 0) * 2);
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i, int i2) {
        float f;
        float f2;
        if (isLargeScreen(context, i, i2)) {
            f = context.getResources().getDisplayMetrics().density;
            f2 = 40.0f;
        } else {
            f = context.getResources().getDisplayMetrics().density;
            f2 = 24.0f;
        }
        return (int) (f * f2);
    }

    public static int getDefaultGridNumbers(ResponsiveUIModel responsiveUIModel) {
        WindowTotalSizeClass windowTotalSizeClass = responsiveUIModel.windowSizeClass().getWindowTotalSizeClass();
        if (windowTotalSizeClass.equals(WindowTotalSizeClass.Compact)) {
            return 4;
        }
        if (windowTotalSizeClass != WindowTotalSizeClass.Expanded) {
            return (windowTotalSizeClass == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClass == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClass == WindowTotalSizeClass.MediumSquare || windowTotalSizeClass == WindowTotalSizeClass.ExpandedLandPortrait || windowTotalSizeClass == WindowTotalSizeClass.ExpandedPortrait) ? 6 : 4;
        }
        return 8;
    }

    public static int getScreenPhysicalHeight(Activity activity) {
        return activity.getWindowManager().getMaximumWindowMetrics().getBounds().height();
    }

    public static int getScreenPhysicalWidth(Activity activity) {
        return activity.getWindowManager().getMaximumWindowMetrics().getBounds().width();
    }

    @Deprecated
    public static boolean isActivityEmbedded(Context context) {
        return false;
    }

    public static boolean isLargePadWindow(Context context, int i, int i2) {
        if (sCouiFoldType == -1) {
            sCouiFoldType = AppFeatureUtil.isFoldDisplayFeature(context) ? 1 : 0;
        }
        return (isLargeScreenDp(i, i2) || isLargeScreenDp(i2, i)) && sCouiFoldType != 1;
    }

    @Deprecated
    public static boolean isLargeScreen(Context context, int i) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isLargeScreenDp(Context context, int i) {
        float f = i;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f), new Dp(f)).getWindowWidthSizeClass() == WindowWidthSizeClass.Expanded;
    }

    public static boolean isMediumScreen(Context context, int i, int i2) {
        WindowTotalSizeClass windowTotalSizeClassFromWidthAndHeight = WindowTotalSizeClass.Companion.fromWidthAndHeight(context, i, i2);
        return windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumSquare || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedLandPortrait;
    }

    public static boolean isMediumScreenDp(int i, int i2) {
        WindowTotalSizeClass windowTotalSizeClassFromWidthAndHeight = WindowTotalSizeClass.Companion.fromWidthAndHeight(new Dp(i), new Dp(i2));
        return windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumPortrait || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumLandScape || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.MediumSquare || windowTotalSizeClassFromWidthAndHeight == WindowTotalSizeClass.ExpandedPortrait;
    }

    public static boolean isSmallScreen(Context context, int i) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i) == WindowWidthSizeClass.Compact;
    }

    @Deprecated
    public static boolean isSmallScreenDp(Context context, int i) {
        float f = i;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f), new Dp(f)).getWindowWidthSizeClass() == WindowWidthSizeClass.Compact;
    }

    public static void measureChildWithPercent(Context context, View view, int i, int i2, int i3, int i4, int i5) {
        if (i4 != 0) {
            if (i5 != 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = (int) calculateWidth(View.MeasureSpec.getSize(i), i4, i2, i3, context);
                view.setLayoutParams(layoutParams);
            } else {
                int size = (View.MeasureSpec.getSize(i) - ((int) calculateWidth(View.MeasureSpec.getSize(i), i4, i2, i3, context))) / 2;
                if (view.getPaddingLeft() == size && view.getPaddingRight() == size) {
                    return;
                }
                view.setPaddingRelative(size, view.getPaddingTop(), size, view.getPaddingBottom());
            }
        }
    }

    public static int measureLayout(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2) {
        int i9;
        int iColumnCount;
        ResponsiveUIModel responsiveUIModelChooseMargin;
        int i10;
        int i11;
        char c;
        MarginType marginType = i4 == 1 ? MarginType.MARGIN_SMALL : MarginType.MARGIN_LARGE;
        Rect rect = sRect;
        view.getWindowVisibleDisplayFrame(rect);
        boolean z3 = i3 == 1 || i3 == 2;
        int screenHeightMetrics = UIUtil.getScreenHeightMetrics(view.getContext());
        int iMax = Math.max(i8, 0);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (size > 0 && (mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            if (DEBUG) {
                StringBuilder sb = new StringBuilder("\npaddingFlag = ");
                DeviceSettingItem$$ExternalSyntheticOutline0.m(i4 == 0 ? "large margin" : "small margin", "\n isAddPadding = ", "\n typeFlag = ", sb, z3);
                RectList$$ExternalSyntheticOutline0.m(i3, iMax, "\n screen width = ", "\n parent width = ", sb);
                RectList$$ExternalSyntheticOutline0.m(size, mode, "\n widthMode = ", "\n widthSize = ", sb);
                sb.append(size);
                sb.append("\n getScreenHeightMetrics = ");
                sb.append(UIUtil.getScreenHeightMetrics(view.getContext()));
                sb.append("\n sRect.height() = ");
                sb.append(rect.height());
                sb.append("\n windowHeight = ");
                sb.append(screenHeightMetrics);
                sb.append("\n requestGridNumber = ");
                i9 = i2;
                Fragment$5$$ExternalSyntheticOutline0.m(i9, TAG, sb);
            } else {
                i9 = i2;
            }
            boolean z4 = z || z2;
            if (z4 && isLargeScreen(view.getContext(), iMax, screenHeightMetrics)) {
                responsiveUIModelChooseMargin = new ResponsiveUIModel(view.getContext(), size, screenHeightMetrics).chooseMargin(marginType);
                iColumnCount = responsiveUIModelChooseMargin.columnCount();
            } else {
                ResponsiveUIModel responsiveUIModelChooseMargin2 = new ResponsiveUIModel(view.getContext(), size, screenHeightMetrics).chooseMargin(marginType);
                iColumnCount = i9;
                responsiveUIModelChooseMargin = responsiveUIModelChooseMargin2;
            }
            int iColumnCount2 = responsiveUIModelChooseMargin.columnCount();
            int childLayerDefaultTypeMargin = (z4 && i3 == 0) ? getChildLayerDefaultTypeMargin(view.getContext(), size, screenHeightMetrics) : responsiveUIModelChooseMargin.margin();
            int defaultGridNumbers = iColumnCount == -1 ? getDefaultGridNumbers(responsiveUIModelChooseMargin) : Math.min(iColumnCount, iColumnCount2);
            int dimensionPixelOffset = z3 ? i3 == 1 ? view.getContext().getResources().getDimensionPixelOffset(R.dimen.grid_list_special_padding) : view.getContext().getResources().getDimensionPixelOffset(R.dimen.grid_card_special_padding) : 0;
            if (DEBUG) {
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("\nisParentChildHierarchy = ", "\n isActivityEmbedded = ", "\n isInPCMode = ", z, z2);
                sbM.append(z4);
                sbM.append("\n isLargeScreen = ");
                sbM.append(isLargeScreen(view.getContext(), iMax, screenHeightMetrics));
                sbM.append("\n columnCount = ");
                RectList$$ExternalSyntheticOutline0.m(iColumnCount2, childLayerDefaultTypeMargin, "\n margin = ", "\n grid number = ", sbM);
                sbM.append(defaultGridNumbers);
                sbM.append("\n special padding = ");
                sbM.append(dimensionPixelOffset);
                Log.d(TAG, sbM.toString());
            }
            float fCalculateWidth = calculateWidth(responsiveUIModelChooseMargin, defaultGridNumbers, dimensionPixelOffset, z3);
            float[] fArr = new float[2];
            calculatePadding(responsiveUIModelChooseMargin, defaultGridNumbers, dimensionPixelOffset, z3, fArr);
            if (DEBUG) {
                StringBuilder sb2 = new StringBuilder("\nBefore verify, contentWidth = ");
                sb2.append(fCalculateWidth);
                sb2.append("\n padding left = ");
                sb2.append(fArr[0]);
                sb2.append(" padding right = ");
                ChildHelper$$ExternalSyntheticOutline0.m(fArr[1], TAG, sb2);
            }
            int i12 = childLayerDefaultTypeMargin * 2;
            float f = size - i12;
            if (fCalculateWidth > f || (z4 && i3 == 0)) {
                if (DEBUG) {
                    ExifInterface$$ExternalSyntheticOutline1.m("measureLayoutWithPercent: ", size, i12, " ", TAG);
                }
                fCalculateWidth = f;
            }
            int i13 = (iColumnCount2 - defaultGridNumbers) / 2;
            if (z4 && i3 == 2) {
                float f2 = childLayerDefaultTypeMargin - dimensionPixelOffset;
                fArr[0] = f2;
                fArr[1] = f2;
            } else if (z4 && i3 == 0) {
                float f3 = childLayerDefaultTypeMargin;
                fArr[1] = f3;
                fArr[0] = f3;
            } else if (fArr[0] + fArr[1] + responsiveUIModelChooseMargin.width(i13, (i13 + defaultGridNumbers) - 1) > size) {
                if (z3) {
                    childLayerDefaultTypeMargin -= dimensionPixelOffset;
                }
                float f4 = childLayerDefaultTypeMargin;
                fArr[1] = f4;
                fArr[0] = f4;
            }
            if (DEBUG) {
                StringBuilder sb3 = new StringBuilder("\nAfter verify, contentWidth = ");
                sb3.append(fCalculateWidth);
                sb3.append("\n padding left = ");
                sb3.append(fArr[0]);
                sb3.append(" padding right = ");
                sb3.append(fArr[1]);
                sb3.append("\n grid position from ");
                sb3.append(i13);
                sb3.append(" to ");
                Fragment$5$$ExternalSyntheticOutline0.m((i13 + defaultGridNumbers) - 1, TAG, sb3);
            }
            if (defaultGridNumbers <= 0) {
                if (i5 == 0) {
                    if (DEBUG) {
                        Log.d(TAG, "Exception Padding mode");
                    }
                    if (view.getPaddingLeft() == fArr[0]) {
                        i10 = 1;
                        if (view.getPaddingRight() != fArr[1]) {
                        }
                    } else {
                        i10 = 1;
                    }
                    view.setPadding(i6, view.getPaddingTop(), i7, view.getPaddingBottom());
                } else {
                    i10 = 1;
                }
                i11 = i5;
            } else if (i5 != 0) {
                i11 = i5;
                i10 = 1;
            } else {
                if (DEBUG) {
                    Log.d(TAG, "Padding mode");
                }
                if (view.getPaddingLeft() == fArr[0]) {
                    c = 1;
                    if (view.getPaddingRight() == fArr[1]) {
                        i11 = i5;
                        i10 = 1;
                    }
                } else {
                    c = 1;
                }
                view.setPadding((int) fArr[0], view.getPaddingTop(), (int) fArr[c], view.getPaddingBottom());
                i11 = i5;
                i10 = 1;
            }
            if (i11 == i10) {
                if (DEBUG) {
                    Log.d(TAG, "Remeasure mode");
                }
                return View.MeasureSpec.makeMeasureSpec((int) fCalculateWidth, 1073741824);
            }
        } else if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m("Skip measure because of parent measure unspecific: widthSize = ", size, mode, "widthMode = ", TAG);
        }
        return i;
    }

    public static void setDebug(boolean z) {
        DEBUG = z;
    }

    public static boolean isLargeScreen(Context context, int i, int i2) {
        return WindowTotalSizeClass.Companion.fromWidthAndHeight(context, i, i2) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isLargeScreenDp(int i, int i2) {
        return WindowTotalSizeClass.Companion.fromWidthAndHeight(new Dp((float) i), new Dp((float) i2)) == WindowTotalSizeClass.Expanded;
    }

    public static boolean isSmallScreenDp(int i) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i)) == WindowWidthSizeClass.Compact;
    }

    @Deprecated
    public static boolean isLargeScreenDp(int i) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i)) == WindowWidthSizeClass.Expanded;
    }

    @Deprecated
    public static boolean isMediumScreen(Context context, int i) {
        return WindowWidthSizeClass.Companion.fromWidth(context, i) == WindowWidthSizeClass.Medium;
    }

    public static int getChildLayerDefaultTypeMargin(Context context, int i) {
        return (int) ((isLargeScreen(context, i) ? 40 : 24) * context.getResources().getDisplayMetrics().density);
    }

    @Deprecated
    public static boolean isMediumScreenDp(Context context, int i) {
        float f = i;
        return WindowSizeClass.Companion.calculateFromSize(new Dp(f), new Dp(f)).getWindowWidthSizeClass() == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static boolean isMediumScreenDp(int i) {
        return WindowWidthSizeClass.Companion.fromWidth(new Dp((float) i)) == WindowWidthSizeClass.Medium;
    }

    @Deprecated
    public static float calculateWidth(float f, int i, int i2, int i3, Context context) {
        return calculateWidth(f, context instanceof Activity ? getScreenPhysicalHeight((Activity) context) : 0, i, i2, i3, context);
    }

    public static float calculateWidth(ResponsiveUIModel responsiveUIModel, int i, int i2, boolean z) {
        float fWidth = responsiveUIModel.width((responsiveUIModel.columnCount() - i) / 2, (i + r0) - 1);
        if (DEBUG) {
            Log.d(TAG, "calculateWidth: width = " + fWidth);
        }
        if (!z) {
            i2 = 0;
        }
        return fWidth + (i2 * 2);
    }

    @Deprecated
    public static int measureLayout(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2) {
        return measureLayout(view, i, i3, i4, i5, i6, i7, i8, i9, z, z2);
    }
}
