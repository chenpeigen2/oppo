package com.oplus.flashback.manager;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.LocaleList;
import android.view.WindowManager;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.flashback.FlashBackDisplay;
import com.oplus.flashback.base.IConfigurationListener;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager$$ExternalSyntheticLambda2;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashback.utils.SurfaceConfigurationUtil;
import com.oplus.flashback.view.widget.FlashMoveTopPopup;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DisplayConfigurationManager implements IDumper {
    public static final String TAG = "DisplayConfigurationManager";
    private static Configuration mConfiguration = null;
    private static Context mContext = null;
    public static int mDensityDpi = 0;
    public static float mFontScale = 0.0f;
    public static int mLayoutDirection = 0;
    private static LocaleList mLocaleList = null;
    public static int mOrientation = 1;
    public static int mUiMode;
    private static WindowManager mWindowManager;
    public static final DisplayConfigurationManager INSTANCE = new DisplayConfigurationManager();
    private static final ArrayList<IConfigurationListener> mConfigurationListeners = new ArrayList<>();

    public static void dispatchLayoutDirectionChanged() {
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "dispatchLayoutDirectionChanged");
        }
        ArrayList<IConfigurationListener> arrayList = mConfigurationListeners;
        synchronized (arrayList) {
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                IConfigurationListener iConfigurationListener = arrayList.get(i2);
                i2++;
                ((FlashViewsWindowManager) iConfigurationListener).getClass();
                FlashBackManager flashBackManager = FlashBackManager.INSTANCE;
                if (flashBackManager.getSize() > 0) {
                    flashBackManager.forAllElements(new FlashViewsWindowManager$$ExternalSyntheticLambda2(i));
                }
            }
        }
    }

    public static void dispatchOrientationChanged(int i) {
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "dispatchOrientationChanged " + i);
        }
        ArrayList<IConfigurationListener> arrayList = mConfigurationListeners;
        synchronized (arrayList) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                IConfigurationListener iConfigurationListener = arrayList.get(i2);
                i2++;
                FlashViewsWindowManager flashViewsWindowManager = (FlashViewsWindowManager) iConfigurationListener;
                flashViewsWindowManager.getClass();
                LogUtils.d("FlashViewsWindowManager", "onOrientationChanged");
                flashViewsWindowManager.recalculatePanelPosition();
            }
        }
    }

    public static final int getAlignValue() {
        return FlashViewUtil.dipToPixel(12);
    }

    public static final int getArrowWidth() {
        return FlashViewUtil.dipToPixel(28);
    }

    public static final int getDisplayOrientation() {
        return mOrientation;
    }

    public static final int getFlashViewsMargin() {
        return FlashViewUtil.dipToPixel(8);
    }

    public static final int getFlashViewsWidth() {
        return FlashViewUtil.dipToPixel(158);
    }

    public static final int getLayoutDirection() {
        return mLayoutDirection;
    }

    public static final Point getPanelDefaultPosition() {
        if (mOrientation == 1) {
            WindowManager windowManager = mWindowManager;
            return windowManager != null ? new Point(((FlashViewUtil.getDisplayBounds(windowManager).width() - getFlashViewsWidth()) - getArrowWidth()) - getAlignValue(), FlashViewUtil.dipToPixel(100)) : new Point(570 - getArrowWidth(), FlashViewUtil.dipToPixel(100));
        }
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(mContext);
        if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
            WindowManager windowManager2 = mWindowManager;
            return windowManager2 != null ? new Point(((FlashViewUtil.getDisplayBounds(windowManager2).width() - getFlashViewsWidth()) - getArrowWidth()) - getAlignValue(), FlashViewUtil.dipToPixel(100)) : new Point(570 - getArrowWidth(), FlashViewUtil.dipToPixel(100));
        }
        WindowManager windowManager3 = mWindowManager;
        return windowManager3 != null ? new Point(((FlashViewUtil.getDisplayBounds(windowManager3).width() - getFlashViewsWidth()) - getArrowWidth()) - getAlignValue(), FlashViewUtil.dipToPixel(42)) : new Point(1809, FlashViewUtil.dipToPixel(42));
    }

    public static final boolean isLandscape$3() {
        return mOrientation == 2;
    }

    public static final boolean isPortrait() {
        return mOrientation == 1;
    }

    public static final void notifyConfigurationChanged(Configuration configuration) {
        int i;
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "notifyConfigurationChanged");
        }
        mConfiguration = configuration;
        FlashBackDisplay flashBackDisplay = FlashBackDisplay.getInstance();
        if (flashBackDisplay.mContext != null) {
            Configuration configuration2 = new Configuration(configuration);
            SurfaceConfigurationUtil.Companion companion = SurfaceConfigurationUtil.Companion;
            companion.resetDisplayDensity();
            int density = companion.getDefaultDisplayDensity().getDensity();
            flashBackDisplay.mDefaultDensityDpi = density;
            Context context = flashBackDisplay.mContext;
            configuration2.densityDpi = density;
            configuration2.fontScale = 1.0f;
            context.getResources().updateConfiguration(configuration2, flashBackDisplay.mContext.getResources().getDisplayMetrics());
        }
        INSTANCE.getClass();
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "dispatchConfigurationChanged");
        }
        ArrayList<IConfigurationListener> arrayList = mConfigurationListeners;
        synchronized (arrayList) {
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                IConfigurationListener iConfigurationListener = arrayList.get(i2);
                i2++;
                ((FlashViewsWindowManager) iConfigurationListener).onConfigurationChanged(configuration);
            }
        }
        float f = configuration.fontScale;
        int i3 = configuration.densityDpi;
        if (f != mFontScale || i3 != mDensityDpi) {
            mDensityDpi = i3;
            mFontScale = f;
            INSTANCE.getClass();
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d(TAG, "dispatchDensityOrFontScaleChanged " + i3 + ", " + f);
            }
            ArrayList<IConfigurationListener> arrayList2 = mConfigurationListeners;
            synchronized (arrayList2) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    IConfigurationListener iConfigurationListener2 = arrayList2.get(i4);
                    i4++;
                    iConfigurationListener2.getClass();
                }
            }
        }
        int i5 = configuration.uiMode & 48;
        if (mUiMode != i5) {
            mUiMode = i5;
            INSTANCE.getClass();
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d(TAG, "dispatchUiModeChanged " + i5);
            }
            ArrayList<IConfigurationListener> arrayList3 = mConfigurationListeners;
            synchronized (arrayList3) {
                int size3 = arrayList3.size();
                int i6 = 0;
                while (i6 < size3) {
                    IConfigurationListener iConfigurationListener3 = arrayList3.get(i6);
                    i6++;
                    FlashMoveTopPopup flashMoveTopPopup = ((FlashViewsWindowManager) iConfigurationListener3).mFlashMoveTopPopup;
                    if (flashMoveTopPopup != null) {
                        flashMoveTopPopup.setVisibility(8);
                    }
                }
            }
        }
        int i7 = mOrientation;
        int i8 = configuration.orientation;
        if (i7 != i8) {
            mOrientation = i8;
            INSTANCE.getClass();
            dispatchOrientationChanged(i8);
        }
        if (!Intrinsics.areEqual(mLocaleList, configuration.getLocales())) {
            LocaleList locales = configuration.getLocales();
            mLocaleList = locales;
            INSTANCE.getClass();
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d(TAG, "dispatchLocalListChanged " + locales);
            }
            ArrayList<IConfigurationListener> arrayList4 = mConfigurationListeners;
            synchronized (arrayList4) {
                int size4 = arrayList4.size();
                while (i < size4) {
                    IConfigurationListener iConfigurationListener4 = arrayList4.get(i);
                    i++;
                    iConfigurationListener4.getClass();
                }
            }
        }
        if (mLayoutDirection != configuration.getLayoutDirection()) {
            mLayoutDirection = configuration.getLayoutDirection();
            INSTANCE.getClass();
            dispatchLayoutDirectionChanged();
        }
    }

    public static final void registerConfigurationListener(IConfigurationListener iConfigurationListener) {
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "registerConfigurationListener " + iConfigurationListener);
        }
        if (iConfigurationListener != null) {
            ArrayList<IConfigurationListener> arrayList = mConfigurationListeners;
            synchronized (arrayList) {
                if (!arrayList.contains(iConfigurationListener)) {
                    arrayList.add(iConfigurationListener);
                }
            }
        }
    }

    public static final void unregisterConfigurationListener(IConfigurationListener iConfigurationListener) {
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "unregisterConfigurationListener " + iConfigurationListener);
        }
        ArrayList<IConfigurationListener> arrayList = mConfigurationListeners;
        synchronized (arrayList) {
            TypeIntrinsics.asMutableCollection(arrayList).remove(iConfigurationListener);
        }
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) {
        int i;
        if (strArr.length != 0 && strArr.length != 1) {
            if (strArr.length != 3 || !Intrinsics.areEqual(strArr[1], "orientation") || (i = Integer.parseInt(strArr[2])) < 0 || i >= 4) {
                return;
            }
            dispatchOrientationChanged(i);
            return;
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("DisplayConfigurationManager:", "  FontScale=", printWriter), mFontScale, printWriter, "  DensityDpi="), mDensityDpi, printWriter, "  UiMode="), mUiMode, printWriter, "  Orientation="), mOrientation, printWriter, "  LocaleList=");
        sbM.append(mLocaleList);
        printWriter.println(sbM.toString());
        ArrayList<IConfigurationListener> arrayList = mConfigurationListeners;
        synchronized (arrayList) {
            printWriter.println("  ConfigurationListeners size = " + arrayList.size());
        }
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        printWriter.println("DisplayConfigurationManager:");
        printWriter.println("1. adb shell dumpsys activity service FlashViewsService display");
        printWriter.println("2. adb shell dumpsys activity service FlashViewsService display orientation 0/1/2/3");
    }

    public final void init(Context context) {
        mWindowManager = (WindowManager) context.getSystemService("window");
        notifyConfigurationChanged(context.getResources().getConfiguration());
        DumpHelper.registerDumper("display", this);
        mContext = context;
    }
}
