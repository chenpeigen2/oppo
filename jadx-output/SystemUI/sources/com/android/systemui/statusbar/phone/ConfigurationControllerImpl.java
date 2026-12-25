package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.graphics.Rect;
import android.os.LocaleList;
import android.os.Trace;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.NotificationChannels;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConfigurationControllerImpl implements ConfigurationController, StatusBarConfigurationController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SysUiConfigurationController";
    public OplusConfigurationControllerEx configurationControllerEx;
    private final Context context;
    public int density;
    public float fontScale;
    public int fontWeightAdjustment;
    public final boolean inCarMode;
    public int layoutDirection;
    private LocaleList localeList;
    public int mLastFlipFont;
    public int mLastFontVariation;
    public int orientation;
    public int smallestScreenWidth;
    public int uiMode;
    private final List<ConfigurationController.ConfigurationListener> listeners = new ArrayList();
    private final Configuration lastConfig = new Configuration();
    private Rect maxBounds = new Rect();
    public int mLastFontStatus = -1;
    public int mLastUserId = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        ConfigurationControllerImpl create(Context context);
    }

    public ConfigurationControllerImpl(Context context) {
        this.context = context;
        this.fontWeightAdjustment = 1;
        Configuration configuration = context.getResources().getConfiguration();
        this.fontScale = configuration.fontScale;
        this.density = configuration.densityDpi;
        this.smallestScreenWidth = configuration.smallestScreenWidthDp;
        this.maxBounds.set(configuration.windowConfiguration.getMaxBounds());
        int i = configuration.uiMode;
        this.inCarMode = (i & 15) == 3;
        this.uiMode = i & 48;
        this.localeList = configuration.getLocales();
        this.layoutDirection = configuration.getLayoutDirection();
        this.fontWeightAdjustment = configuration.fontWeightAdjustment;
        getLastConfig().updateFrom(configuration);
        updateNotificationFontWeight(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(ConfigurationController.ConfigurationListener configurationListener) {
        synchronized (getListeners()) {
            if (!getListeners().contains(configurationListener)) {
                getListeners().add(configurationListener);
            }
        }
        configurationListener.onDensityOrFontScaleChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    public void dispatchOnMovedToDisplay(int i, Configuration configuration) {
        ArrayList arrayList;
        synchronized (getListeners()) {
            arrayList = new ArrayList(getListeners());
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ConfigurationController.ConfigurationListener configurationListener = (ConfigurationController.ConfigurationListener) obj;
            if (getListeners().contains(configurationListener)) {
                configurationListener.onMovedToDisplay(i, configuration);
            }
        }
    }

    public final OplusConfigurationControllerEx getConfigurationControllerEx() {
        OplusConfigurationControllerEx oplusConfigurationControllerEx = this.configurationControllerEx;
        if (oplusConfigurationControllerEx != null) {
            return oplusConfigurationControllerEx;
        }
        return null;
    }

    public Configuration getLastConfig() {
        return this.lastConfig;
    }

    public List<ConfigurationController.ConfigurationListener> getListeners() {
        return this.listeners;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public String getNightModeName() {
        int i = this.uiMode & 48;
        return i != 0 ? i != 16 ? i != 32 ? KeyBaseController.VALUE_START_RESULT_ERROR : "night" : "day" : "undefined";
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final boolean isLayoutRtl() {
        return this.layoutDirection == 1;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final void notifyThemeChanged() {
        ArrayList arrayList;
        Trace.traceBegin(8L, "notifyThemeChanged");
        synchronized (getListeners()) {
            arrayList = new ArrayList(getListeners());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ConfigurationController.ConfigurationListener configurationListener = (ConfigurationController.ConfigurationListener) obj;
            if (getListeners().contains(configurationListener)) {
                Trace.traceBegin(8L, (configurationListener != null ? configurationListener.toString() : null) + "_onThemeChanged");
                if (configurationListener != null) {
                    configurationListener.onThemeChanged();
                }
                Trace.traceEnd(8L);
            }
        }
        Trace.traceEnd(8L);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    public void onConfigurationChanged(Configuration configuration) {
        ArrayList arrayList;
        getConfigurationControllerEx().onConfigurationChanged(configuration, this.context);
        synchronized (getListeners()) {
            arrayList = new ArrayList(getListeners());
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ConfigurationController.ConfigurationListener configurationListener = (ConfigurationController.ConfigurationListener) obj;
            if (getListeners().contains(configurationListener) && configurationListener != null) {
                configurationListener.onConfigChanged(configuration);
            }
        }
        float f = configuration.fontScale;
        int i3 = configuration.densityDpi;
        int i4 = configuration.uiMode & 48;
        int i5 = configuration.fontWeightAdjustment;
        boolean z = i4 != this.uiMode;
        if (i3 != this.density || f != this.fontScale || ((this.inCarMode && z) || i5 != this.fontWeightAdjustment)) {
            int size2 = arrayList.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                ConfigurationController.ConfigurationListener configurationListener2 = (ConfigurationController.ConfigurationListener) obj2;
                if (getListeners().contains(configurationListener2) && configurationListener2 != null) {
                    configurationListener2.onDensityOrFontScaleChanged();
                }
            }
            this.density = i3;
            this.fontScale = f;
            this.fontWeightAdjustment = i5;
        }
        int i7 = configuration.smallestScreenWidthDp;
        if (i7 != this.smallestScreenWidth) {
            this.smallestScreenWidth = i7;
            int size3 = arrayList.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList.get(i8);
                i8++;
                ConfigurationController.ConfigurationListener configurationListener3 = (ConfigurationController.ConfigurationListener) obj3;
                if (getListeners().contains(configurationListener3) && configurationListener3 != null) {
                    configurationListener3.onSmallestScreenWidthChanged();
                }
            }
        }
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        if (!Intrinsics.areEqual(maxBounds, this.maxBounds)) {
            this.maxBounds.set(maxBounds);
            int size4 = arrayList.size();
            int i9 = 0;
            while (i9 < size4) {
                Object obj4 = arrayList.get(i9);
                i9++;
                ConfigurationController.ConfigurationListener configurationListener4 = (ConfigurationController.ConfigurationListener) obj4;
                if (getListeners().contains(configurationListener4) && configurationListener4 != null) {
                    configurationListener4.onMaxBoundsChanged();
                }
            }
        }
        LocaleList locales = configuration.getLocales();
        if (!Intrinsics.areEqual(locales, this.localeList)) {
            this.localeList = locales;
            int size5 = arrayList.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj5 = arrayList.get(i10);
                i10++;
                ConfigurationController.ConfigurationListener configurationListener5 = (ConfigurationController.ConfigurationListener) obj5;
                if (getListeners().contains(configurationListener5) && configurationListener5 != null) {
                    configurationListener5.onLocaleListChanged();
                }
            }
            NotificationChannels.createAll(this.context);
        }
        if (z) {
            this.context.getTheme().applyStyle(this.context.getThemeResId(), true);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(this.uiMode, i4, "onUiModeChanged this.uiMode: ", ", uiMode: "), null, 8);
            this.uiMode = i4;
            int size6 = arrayList.size();
            int i11 = 0;
            while (i11 < size6) {
                Object obj6 = arrayList.get(i11);
                i11++;
                ConfigurationController.ConfigurationListener configurationListener6 = (ConfigurationController.ConfigurationListener) obj6;
                if (getListeners().contains(configurationListener6) && configurationListener6 != null) {
                    configurationListener6.onUiModeChanged();
                }
            }
        }
        int flipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        if (flipFont != this.mLastFlipFont) {
            this.mLastFlipFont = flipFont;
            int size7 = arrayList.size();
            int i12 = 0;
            while (i12 < size7) {
                Object obj7 = arrayList.get(i12);
                i12++;
                ConfigurationController.ConfigurationListener configurationListener7 = (ConfigurationController.ConfigurationListener) obj7;
                if (getListeners().contains(configurationListener7) && configurationListener7 != null) {
                    configurationListener7.onFontChanged(configuration);
                }
            }
        }
        if (this.layoutDirection != configuration.getLayoutDirection()) {
            this.layoutDirection = configuration.getLayoutDirection();
            int size8 = arrayList.size();
            int i13 = 0;
            while (i13 < size8) {
                Object obj8 = arrayList.get(i13);
                i13++;
                ConfigurationController.ConfigurationListener configurationListener8 = (ConfigurationController.ConfigurationListener) obj8;
                if (getListeners().contains(configurationListener8) && configurationListener8 != null) {
                    configurationListener8.onLayoutDirectionChanged(this.layoutDirection == 1);
                }
            }
        }
        int iUpdateFrom = getLastConfig().updateFrom(configuration);
        if ((Integer.MIN_VALUE & iUpdateFrom) != 0 || (134217728 & iUpdateFrom) != 0) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(iUpdateFrom, "onThemeChanged: config diff : "), null, 8);
            int size9 = arrayList.size();
            int i14 = 0;
            while (i14 < size9) {
                Object obj9 = arrayList.get(i14);
                i14++;
                ConfigurationController.ConfigurationListener configurationListener9 = (ConfigurationController.ConfigurationListener) obj9;
                if (getListeners().contains(configurationListener9)) {
                    if (configurationListener9 != null) {
                        configurationListener9.onThemeChanged();
                    }
                    if (configurationListener9 != null) {
                        configurationListener9.onOverlayChanged();
                    }
                }
            }
        }
        int i15 = configuration.orientation;
        if (this.orientation != i15) {
            this.orientation = i15;
            int size10 = arrayList.size();
            int i16 = 0;
            while (i16 < size10) {
                Object obj10 = arrayList.get(i16);
                i16++;
                ConfigurationController.ConfigurationListener configurationListener10 = (ConfigurationController.ConfigurationListener) obj10;
                if (getListeners().contains(configurationListener10) && configurationListener10 != null) {
                    configurationListener10.onOrientationChanged(this.orientation);
                }
            }
        }
        if (updateNotificationFontWeight(configuration)) {
            int size11 = arrayList.size();
            while (i < size11) {
                Object obj11 = arrayList.get(i);
                i++;
                ConfigurationController.ConfigurationListener configurationListener11 = (ConfigurationController.ConfigurationListener) obj11;
                if (getListeners().contains(configurationListener11) && configurationListener11 != null) {
                    configurationListener11.onFontWeightChanged();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(ConfigurationController.ConfigurationListener configurationListener) {
        synchronized (getListeners()) {
            getListeners().remove(configurationListener);
        }
    }

    public final void setConfigurationControllerEx(OplusConfigurationControllerEx oplusConfigurationControllerEx) {
        this.configurationControllerEx = oplusConfigurationControllerEx;
    }

    public final boolean updateNotificationFontWeight(Configuration configuration) {
        int fontVariation = OplusBaseConfigurationAddon.getFontVariation(configuration);
        int fontVariationStatus = OplusBaseConfigurationAddon.getFontVariationStatus(configuration);
        int userId = OplusBaseConfigurationAddon.getUserId(configuration);
        if (fontVariation == this.mLastFontVariation && this.mLastFontStatus == fontVariationStatus && this.mLastUserId == userId) {
            return false;
        }
        this.mLastFontVariation = fontVariation;
        this.mLastFontStatus = fontVariationStatus;
        this.mLastUserId = userId;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onConfigChanged font weight ", fontVariation, fontVariationStatus, ", status ", ", userId ");
        sbM.append(userId);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        return true;
    }
}
