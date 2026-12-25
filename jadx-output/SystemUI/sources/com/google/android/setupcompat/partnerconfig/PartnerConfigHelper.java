package com.google.android.setupcompat.partnerconfig;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.util.TypedValue;
import androidx.window.embedding.ActivityEmbeddingController;
import com.android.systemui.R;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import java.util.EnumMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PartnerConfigHelper {
    public static final String CALL_METHOD_GET_SUW_SESSION_ID = "getSuwSessionId";
    public static final String EMBEDDED_ACTIVITY_RESOURCE_SUFFIX = "_embedded_activity";
    public static final String EXTRA_SUW_SESSION_ID_INT_64 = "suwSessionIdInt64";
    static final String FORCE_TWO_PANE_SUFFIX = "_two_pane";
    public static final String GET_SUW_DEFAULT_THEME_STRING_METHOD = "suwDefaultThemeString";
    public static final Object GLIF_EXPRESSIVE_BUNDLE_LOCK = new Object();
    public static final String GLIF_EXPRESSIVE_RESOURCE_SUFFIX = "_expressive";
    public static final String IS_ANIMATED_ICON_ENABLED = "isAnimatedIconEnabled";
    public static final String IS_ANIMATED_QR_CODE_ENABLED = "isAnimatedQrCodeEnabled";
    public static final String IS_DELIGHTFUL_SETUP_ENABLED = "isDelightfulSetupEnabled";
    public static final String IS_DYNAMIC_COLOR_ENABLED_METHOD = "isDynamicColorEnabled";
    public static final String IS_EMBEDDED_ACTIVITY_ONE_PANE_ENABLED_METHOD = "isEmbeddedActivityOnePaneEnabled";
    public static final String IS_ENHANCED_SETUP_DESIGN_METRICS_ENABLED = "isEnhancedSetupDesignMetricsEnabled";
    public static final String IS_EXTENDED_PARTNER_CONFIG_ENABLED_METHOD = "isExtendedPartnerConfigEnabled";
    public static final String IS_FONT_WEIGHT_ENABLED_METHOD = "isFontWeightEnabled";
    public static final String IS_FORCE_TWO_PANE_ENABLED_METHOD = "isForceTwoPaneEnabled";
    public static final String IS_FULL_DYNAMIC_COLOR_ENABLED_METHOD = "isFullDynamicColorEnabled";
    public static final String IS_GLIF_EXPRESSIVE_ENABLED = "isGlifExpressiveEnabled";
    public static final String IS_KEYBOARD_FOCUS_ENHANCEMENT_ENABLED_METHOD = "isKeyboardFocusEnhancementEnabled";
    public static final String IS_MATERIAL_YOU_STYLE_ENABLED_METHOD = "IsMaterialYouStyleEnabled";
    public static final String IS_NEUTRAL_BUTTON_STYLE_ENABLED_METHOD = "isNeutralButtonStyleEnabled";
    public static final String IS_ONE_TAP_ENABLED = "isOneTapEnabled";
    public static final String IS_SUW_DAY_NIGHT_ENABLED_METHOD = "isSuwDayNightEnabled";
    public static final String IS_SUW_DISABLE_TRANSITIONS_IN_MODAL_VIEW_ACTIVE = "isSuwDisableTransitionsInModalViewActive";
    public static final String IS_SUW_USE_A11Y_SHORTCUT_ENABLED = "isSuwUseA11yShortcutEnabled";
    public static final String IS_SUW_USE_DESKTOP_LAYOUT_ENABLED = "isSuwUseDesktopLayoutEnabled";
    public static final String IS_SUW_USE_FOCUS_RING_ENABLED = "isSuwUseFocusRingEnabled";
    public static final String IS_SUW_USE_MODAL_DIALOG_ENABLED = "isSuwUseModalDialogEnabled";
    public static final String KEY_FALLBACK_CONFIG = "fallbackConfig";
    public static final String MATERIAL_YOU_RESOURCE_SUFFIX = "_material_you";
    public static final String SUW_GET_PARTNER_CONFIG_METHOD = "getOverlayConfig";
    public static final String SUW_PACKAGE_NAME = "com.google.android.setupwizard";
    public static Bundle applyDynamicColorBundle = null;
    public static Bundle applyEmbeddedActivityOnePaneBundle = null;
    public static Bundle applyExtendedPartnerConfigBundle = null;
    public static Bundle applyFontWeightBundle = null;
    public static Bundle applyForceTwoPaneBundle = null;
    public static Bundle applyFullDynamicColorBundle = null;
    public static Bundle applyGlifExpressiveBundle = null;
    public static Bundle applyMaterialYouConfigBundle = null;
    public static Bundle applyNeutralButtonStyleBundle = null;
    static Bundle applyTransitionBundle = null;
    public static AnonymousClass1 contentObserver = null;
    public static Bundle enableAnimatedIconBundle = null;
    public static Bundle enableAnimatedQrCodeBundle = null;
    public static Bundle enableDelightfulSetupBundle = null;
    public static Bundle enableMetricsLoggingBundle = null;
    public static PartnerConfigHelper instance = null;
    public static Bundle keyboardFocusEnhancementBundle = null;
    public static Bundle oneTapBundle = null;
    public static boolean savedConfigEmbeddedActivityMode = false;
    public static int savedConfigUiMode = 0;
    public static int savedOrientation = 1;
    public static int savedScreenHeight;
    public static int savedScreenWidth;
    public static Bundle suwDayNightEnabledBundle;
    public static Bundle suwDefaultThemeBundle;
    public static Bundle suwJoinedUpLoadingBundle;
    public static Bundle suwUseA11yShortcutBundle;
    public static Bundle suwUseDesktopLayoutBundle;
    public static Bundle suwUseFocusRingBundle;
    final EnumMap<PartnerConfig, Object> partnerResourceCache;
    Bundle resultBundle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.partnerconfig.PartnerConfigHelper$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContentObserver {
        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            PartnerConfigHelper.resetInstance();
        }
    }

    public PartnerConfigHelper(Context context) {
        this.resultBundle = null;
        EnumMap<PartnerConfig, Object> enumMap = new EnumMap<>(PartnerConfig.class);
        this.partnerResourceCache = enumMap;
        Bundle bundle = this.resultBundle;
        if (bundle == null || bundle.isEmpty()) {
            try {
                this.resultBundle = context.getContentResolver().call(getContentUri(), SUW_GET_PARTNER_CONFIG_METHOD, (String) null, (Bundle) null);
                enumMap.clear();
                StringBuilder sb = new StringBuilder("PartnerConfigsBundle=");
                Bundle bundle2 = this.resultBundle;
                sb.append(bundle2 != null ? Integer.valueOf(bundle2.size()) : "(null)");
                Log.i("PartnerConfigHelper", sb.toString());
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "Fail to get config from suw provider");
            }
        }
        if (isSetupWizardDayNightEnabled(context)) {
            if (contentObserver != null) {
                try {
                    context.getContentResolver().unregisterContentObserver(contentObserver);
                    contentObserver = null;
                } catch (IllegalArgumentException | NullPointerException | SecurityException e) {
                    Log.w("PartnerConfigHelper", "Failed to unregister content observer: " + e);
                }
            }
            Uri contentUri = getContentUri();
            try {
                contentObserver = new AnonymousClass1(null);
                context.getContentResolver().registerContentObserver(contentUri, true, contentObserver);
            } catch (IllegalArgumentException | NullPointerException | SecurityException e2) {
                Log.w("PartnerConfigHelper", "Failed to register content observer for " + contentUri + IssueRecordingState.TAG_TITLE_DELIMITER + e2);
            }
        }
    }

    public static synchronized PartnerConfigHelper get(Context context) {
        try {
            if (!isValidInstance(context)) {
                instance = new PartnerConfigHelper(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static Uri getContentUri() {
        return new Uri.Builder().scheme("content").authority("com.google.android.setupwizard.partner").build();
    }

    public static Bundle getPartnerBundle(Context context, String str, Bundle bundle) {
        if (bundle != null && !bundle.isEmpty()) {
            return bundle;
        }
        try {
            return context.getContentResolver().call(getContentUri(), str, (String) null, (Bundle) null);
        } catch (IllegalArgumentException | SecurityException unused) {
            Log.w("PartnerConfigHelper", str.concat(" status is unknown; return as false."));
            return null;
        }
    }

    public static TypedValue getTypedValueFromResource(Resources resources, int i) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        if (typedValue.type == 5) {
            return typedValue;
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValue.type) + " is not valid");
    }

    public static boolean isEmbeddedActivityOnePaneEnabled(Context context) {
        if (applyEmbeddedActivityOnePaneBundle == null) {
            try {
                applyEmbeddedActivityOnePaneBundle = context.getContentResolver().call(getContentUri(), IS_EMBEDDED_ACTIVITY_ONE_PANE_ENABLED_METHOD, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "SetupWizard one-pane support in embedded activity status unknown; return as false.");
                applyEmbeddedActivityOnePaneBundle = null;
                return false;
            }
        }
        Bundle bundle = applyEmbeddedActivityOnePaneBundle;
        return bundle != null && bundle.getBoolean(IS_EMBEDDED_ACTIVITY_ONE_PANE_ENABLED_METHOD, false);
    }

    public static boolean isEnhancedSetupDesignMetricsEnabled(Context context) {
        Bundle bundle = enableMetricsLoggingBundle;
        if (bundle == null || bundle.isEmpty()) {
            try {
                enableMetricsLoggingBundle = context.getContentResolver().call(getContentUri(), IS_ENHANCED_SETUP_DESIGN_METRICS_ENABLED, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "Method isEnhancedSetupDesignMetricsEnabled is unknown");
                enableMetricsLoggingBundle = null;
                return false;
            }
        }
        Bundle bundle2 = enableMetricsLoggingBundle;
        if (bundle2 == null || bundle2.isEmpty()) {
            return false;
        }
        return enableMetricsLoggingBundle.getBoolean(IS_ENHANCED_SETUP_DESIGN_METRICS_ENABLED, false);
    }

    public static boolean isFontWeightEnabled(Context context) {
        if (applyFontWeightBundle == null) {
            try {
                applyFontWeightBundle = context.getContentResolver().call(getContentUri(), IS_FONT_WEIGHT_ENABLED_METHOD, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "Font weight supporting status unknown; return as false.");
                applyFontWeightBundle = null;
                return false;
            }
        }
        Bundle bundle = applyFontWeightBundle;
        return bundle != null && bundle.getBoolean(IS_FONT_WEIGHT_ENABLED_METHOD, true);
    }

    public static synchronized boolean isForceTwoPaneEnabled(Context context) {
        Bundle bundle;
        Bundle bundle2 = applyForceTwoPaneBundle;
        if (bundle2 != null && !bundle2.isEmpty()) {
            bundle = applyForceTwoPaneBundle;
            if (bundle != null) {
            }
            return false;
        }
        try {
            applyForceTwoPaneBundle = context.getContentResolver().call(getContentUri(), IS_FORCE_TWO_PANE_ENABLED_METHOD, (String) null, (Bundle) null);
        } catch (IllegalArgumentException | SecurityException unused) {
            Log.w("PartnerConfigHelper", "isForceTwoPaneEnabled status is unknown; return as false.");
        }
        bundle = applyForceTwoPaneBundle;
        if (bundle != null || bundle.isEmpty()) {
            return false;
        }
        return applyForceTwoPaneBundle.getBoolean(IS_FORCE_TWO_PANE_ENABLED_METHOD, false);
    }

    public static boolean isGlifExpressiveEnabled(Context context) {
        synchronized (GLIF_EXPRESSIVE_BUNDLE_LOCK) {
            Bundle bundle = applyGlifExpressiveBundle;
            if (bundle == null || bundle.isEmpty()) {
                try {
                    applyGlifExpressiveBundle = context.getContentResolver().call(getContentUri(), IS_GLIF_EXPRESSIVE_ENABLED, (String) null, (Bundle) null);
                } catch (IllegalArgumentException | SecurityException unused) {
                    Log.w("PartnerConfigHelper", "isGlifExpressiveEnabled status is unknown; return as false.");
                }
            }
            Bundle bundle2 = applyGlifExpressiveBundle;
            if (bundle2 != null && !bundle2.isEmpty()) {
                return bundle2.getBoolean(IS_GLIF_EXPRESSIVE_ENABLED, false);
            }
            if (context.getTheme() != null) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.sucGlifExpressiveStyleEnabled});
                boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
                typedArrayObtainStyledAttributes.recycle();
                Log.i("PartnerConfigHelper", "isGlifExpressiveStyleEnabled is " + z);
                if (z) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean isSetupWizardDayNightEnabled(Context context) {
        if (suwDayNightEnabledBundle == null) {
            try {
                suwDayNightEnabledBundle = context.getContentResolver().call(getContentUri(), IS_SUW_DAY_NIGHT_ENABLED_METHOD, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "SetupWizard DayNight supporting status unknown; return as false.");
                suwDayNightEnabledBundle = null;
                return false;
            }
        }
        Bundle bundle = suwDayNightEnabledBundle;
        return bundle != null && bundle.getBoolean(IS_SUW_DAY_NIGHT_ENABLED_METHOD, false);
    }

    public static boolean isSetupWizardDynamicColorEnabled(Context context) {
        if (applyDynamicColorBundle == null) {
            try {
                applyDynamicColorBundle = context.getContentResolver().call(getContentUri(), IS_DYNAMIC_COLOR_ENABLED_METHOD, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "SetupWizard dynamic color supporting status unknown; return as false.");
                applyDynamicColorBundle = null;
                return false;
            }
        }
        Bundle bundle = applyDynamicColorBundle;
        return bundle != null && bundle.getBoolean(IS_DYNAMIC_COLOR_ENABLED_METHOD, false);
    }

    public static boolean isSetupWizardFullDynamicColorEnabled(Context context) {
        if (applyFullDynamicColorBundle == null) {
            try {
                applyFullDynamicColorBundle = context.getContentResolver().call(getContentUri(), IS_FULL_DYNAMIC_COLOR_ENABLED_METHOD, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "SetupWizard full dynamic color supporting status unknown; return as false.");
                applyFullDynamicColorBundle = null;
                return false;
            }
        }
        Bundle bundle = applyFullDynamicColorBundle;
        return bundle != null && bundle.getBoolean(IS_FULL_DYNAMIC_COLOR_ENABLED_METHOD, false);
    }

    public static boolean isSuwUseFocusRingEnabled(Context context) {
        Bundle partnerBundle = getPartnerBundle(context, IS_SUW_USE_FOCUS_RING_ENABLED, suwUseFocusRingBundle);
        suwUseFocusRingBundle = partnerBundle;
        if (partnerBundle == null || partnerBundle.isEmpty()) {
            return false;
        }
        return suwUseFocusRingBundle.getBoolean(IS_SUW_USE_FOCUS_RING_ENABLED, false);
    }

    public static boolean isValidInstance(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (instance == null) {
            savedConfigEmbeddedActivityMode = isEmbeddedActivityOnePaneEnabled(context);
            savedConfigUiMode = configuration.uiMode & 48;
            savedOrientation = configuration.orientation;
            savedScreenWidth = configuration.screenWidthDp;
            savedScreenHeight = configuration.screenHeightDp;
            return false;
        }
        boolean z = isSetupWizardDayNightEnabled(context) && (configuration.uiMode & 48) != savedConfigUiMode;
        boolean zIsEmbeddedActivityOnePaneEnabled = isEmbeddedActivityOnePaneEnabled(context);
        if (!z && zIsEmbeddedActivityOnePaneEnabled == savedConfigEmbeddedActivityMode && configuration.orientation == savedOrientation && configuration.screenWidthDp == savedScreenWidth && configuration.screenHeightDp == savedScreenHeight) {
            return true;
        }
        savedConfigUiMode = configuration.uiMode & 48;
        savedOrientation = configuration.orientation;
        savedScreenHeight = configuration.screenHeightDp;
        savedScreenWidth = configuration.screenWidthDp;
        resetInstance();
        return false;
    }

    public static Activity lookupActivityFromContext(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return lookupActivityFromContext(((ContextWrapper) context).getBaseContext());
        }
        Path$$ExternalSyntheticBUOutline0.m("Cannot find instance of Activity in parent tree");
        return null;
    }

    public static synchronized void resetInstance() {
        instance = null;
        suwDayNightEnabledBundle = null;
        applyExtendedPartnerConfigBundle = null;
        applyMaterialYouConfigBundle = null;
        applyDynamicColorBundle = null;
        applyFullDynamicColorBundle = null;
        applyNeutralButtonStyleBundle = null;
        applyEmbeddedActivityOnePaneBundle = null;
        suwDefaultThemeBundle = null;
        applyTransitionBundle = null;
        applyForceTwoPaneBundle = null;
        applyGlifExpressiveBundle = null;
        keyboardFocusEnhancementBundle = null;
        enableDelightfulSetupBundle = null;
        enableAnimatedIconBundle = null;
        enableAnimatedQrCodeBundle = null;
        enableMetricsLoggingBundle = null;
        suwJoinedUpLoadingBundle = null;
        oneTapBundle = null;
        suwUseDesktopLayoutBundle = null;
        suwUseA11yShortcutBundle = null;
        suwUseFocusRingBundle = null;
    }

    public static boolean shouldApplyExtendedPartnerConfig(Context context) {
        if (applyExtendedPartnerConfigBundle == null) {
            try {
                applyExtendedPartnerConfigBundle = context.getContentResolver().call(getContentUri(), IS_EXTENDED_PARTNER_CONFIG_ENABLED_METHOD, (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w("PartnerConfigHelper", "SetupWizard extended partner configs supporting status unknown; return as false.");
                applyExtendedPartnerConfigBundle = null;
                return false;
            }
        }
        Bundle bundle = applyExtendedPartnerConfigBundle;
        return bundle != null && bundle.getBoolean(IS_EXTENDED_PARTNER_CONFIG_ENABLED_METHOD, false);
    }

    public static boolean shouldApplyModalDialog(Context context) {
        Bundle bundleCall;
        try {
            bundleCall = context.getContentResolver().call(getContentUri(), IS_SUW_USE_MODAL_DIALOG_ENABLED, (String) null, (Bundle) null);
        } catch (IllegalArgumentException | SecurityException unused) {
            Log.w("PartnerConfigHelper", "Method isSuwUseModalDialogEnabled is unknown");
        }
        boolean z = (bundleCall == null || bundleCall.isEmpty()) ? false : bundleCall.getBoolean(IS_SUW_USE_MODAL_DIALOG_ENABLED, false);
        return z && isGlifExpressiveEnabled(context) && Settings.Secure.getInt(context.getContentResolver(), "user_setup_complete", 0) != 1;
    }

    public final boolean getBoolean(Context context, PartnerConfig partnerConfig, boolean z) throws Resources.NotFoundException {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.BOOL) {
            Path$$ExternalSyntheticBUOutline0.m("Not a bool resource");
            return false;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return ((Boolean) this.partnerResourceCache.get(partnerConfig)).booleanValue();
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            z = resourceEntryFromKey.getResources().getBoolean(resourceEntryFromKey.getResourceId());
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) Boolean.valueOf(z));
            return z;
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return z;
        }
    }

    public final int getColor(Context context, PartnerConfig partnerConfig) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        int color = 0;
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.COLOR) {
            Path$$ExternalSyntheticBUOutline0.m("Not a color resource");
            return 0;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return ((Integer) this.partnerResourceCache.get(partnerConfig)).intValue();
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            Resources resources = resourceEntryFromKey.getResources();
            int resourceId = resourceEntryFromKey.getResourceId();
            TypedValue typedValue = new TypedValue();
            resources.getValue(resourceId, typedValue, true);
            if (typedValue.type == 1 && typedValue.data == 0) {
                return 0;
            }
            color = resources.getColor(resourceId, null);
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) Integer.valueOf(color));
            return color;
        } catch (NullPointerException unused) {
            return color;
        }
    }

    public final float getDimension(Context context, PartnerConfig partnerConfig, float f) throws Resources.NotFoundException {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.DIMENSION) {
            Path$$ExternalSyntheticBUOutline0.m("Not a dimension resource");
            return 0.0f;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return ((TypedValue) this.partnerResourceCache.get(partnerConfig)).getDimension(context.getResources().getDisplayMetrics());
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            Resources resources = resourceEntryFromKey.getResources();
            int resourceId = resourceEntryFromKey.getResourceId();
            f = resources.getDimension(resourceId);
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) getTypedValueFromResource(resources, resourceId));
            return ((TypedValue) this.partnerResourceCache.get(partnerConfig)).getDimension(context.getResources().getDisplayMetrics());
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return f;
        }
    }

    public final Drawable getDrawable(Context context, PartnerConfig partnerConfig) throws Resources.NotFoundException {
        Drawable drawable = null;
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.DRAWABLE) {
            Path$$ExternalSyntheticBUOutline0.m("Not a drawable resource");
            return null;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return (Drawable) this.partnerResourceCache.get(partnerConfig);
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            Resources resources = resourceEntryFromKey.getResources();
            int resourceId = resourceEntryFromKey.getResourceId();
            TypedValue typedValue = new TypedValue();
            resources.getValue(resourceId, typedValue, true);
            if (typedValue.type == 1 && typedValue.data == 0) {
                return null;
            }
            drawable = resources.getDrawable(resourceId, null);
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) drawable);
            return drawable;
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return drawable;
        }
    }

    public final float getFraction(Context context, PartnerConfig partnerConfig) {
        float fraction = 0.0f;
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.FRACTION) {
            Path$$ExternalSyntheticBUOutline0.m("Not a fraction resource");
            return 0.0f;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return ((Float) this.partnerResourceCache.get(partnerConfig)).floatValue();
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            fraction = resourceEntryFromKey.getResources().getFraction(resourceEntryFromKey.getResourceId(), 1, 1);
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) Float.valueOf(fraction));
            return fraction;
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return fraction;
        }
    }

    public final ResourceEntry getIllustrationResourceEntry(Context context, PartnerConfig partnerConfig) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        ResourceEntry resourceEntryFromKey;
        TypedValue typedValue;
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.ILLUSTRATION) {
            Path$$ExternalSyntheticBUOutline0.m("Not a illustration resource");
            return null;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return (ResourceEntry) this.partnerResourceCache.get(partnerConfig);
        }
        try {
            resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            Resources resources = resourceEntryFromKey.getResources();
            int resourceId = resourceEntryFromKey.getResourceId();
            typedValue = new TypedValue();
            resources.getValue(resourceId, typedValue, true);
        } catch (NullPointerException unused) {
        }
        if (typedValue.type == 1 && typedValue.data == 0) {
            return null;
        }
        this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) resourceEntryFromKey);
        return resourceEntryFromKey;
    }

    public final int getInteger(Context context, PartnerConfig partnerConfig, int i) throws Resources.NotFoundException {
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.INTEGER) {
            Path$$ExternalSyntheticBUOutline0.m("Not a integer resource");
            return 0;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return ((Integer) this.partnerResourceCache.get(partnerConfig)).intValue();
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            i = resourceEntryFromKey.getResources().getInteger(resourceEntryFromKey.getResourceId());
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) Integer.valueOf(i));
            return i;
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x017f A[Catch: NameNotFoundException | NotFoundException -> 0x019c, TRY_LEAVE, TryCatch #1 {NameNotFoundException | NotFoundException -> 0x019c, blocks: (B:8:0x0027, B:10:0x004b, B:12:0x0062, B:14:0x0070, B:19:0x0080, B:21:0x008a, B:23:0x00ae, B:30:0x00cf, B:30:0x00cf, B:32:0x00f3, B:32:0x00f3, B:33:0x0109, B:33:0x0109, B:35:0x0117, B:35:0x0117, B:52:0x0151, B:54:0x015b, B:56:0x017f), top: B:68:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.setupcompat.partnerconfig.ResourceEntry getResourceEntryFromKey(android.content.Context r7, java.lang.String r8) throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.getResourceEntryFromKey(android.content.Context, java.lang.String):com.google.android.setupcompat.partnerconfig.ResourceEntry");
    }

    public final String getString(Context context, PartnerConfig partnerConfig) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        String string = null;
        if (partnerConfig.getResourceType() != PartnerConfig.ResourceType.STRING) {
            Path$$ExternalSyntheticBUOutline0.m("Not a string resource");
            return null;
        }
        if (this.partnerResourceCache.containsKey(partnerConfig)) {
            return (String) this.partnerResourceCache.get(partnerConfig);
        }
        try {
            ResourceEntry resourceEntryFromKey = getResourceEntryFromKey(context, partnerConfig.getResourceName());
            string = resourceEntryFromKey.getResources().getString(resourceEntryFromKey.getResourceId());
            this.partnerResourceCache.put((EnumMap<PartnerConfig, Object>) partnerConfig, (PartnerConfig) string);
            return string;
        } catch (NullPointerException unused) {
            return string;
        }
    }

    public boolean isActivityEmbedded(Context context) {
        try {
            Activity activityLookupActivityFromContext = lookupActivityFromContext(context);
            return isEmbeddedActivityOnePaneEnabled(context) && ActivityEmbeddingController.getInstance(activityLookupActivityFromContext).isActivityEmbedded(activityLookupActivityFromContext);
        } catch (IllegalArgumentException unused) {
            Log.w("PartnerConfigHelper", "Not a Activity instance in parent tree");
            return false;
        }
    }

    public final boolean isAvailable() {
        Bundle bundle = this.resultBundle;
        return (bundle == null || bundle.isEmpty()) ? false : true;
    }

    public final boolean isPartnerConfigAvailable(PartnerConfig partnerConfig) {
        return isAvailable() && this.resultBundle.containsKey(partnerConfig.getResourceName());
    }
}
