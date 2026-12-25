package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.systemui.Prefs;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuInfoRepository {
    public static final boolean DEBUG;
    public final MenuInfoRepository$$ExternalSyntheticLambda0 mA11yServicesStateChangeListener;
    public final AccessibilityManager mAccessibilityManager;

    @VisibleForTesting
    final ComponentCallbacks mComponentCallbacks;
    public final Configuration mConfiguration;
    public final Context mContext;
    public final Context mCurrentUserContext;
    public final Handler mHandler;
    public final HearingAidDeviceManager mHearingAidDeviceManager;
    public final MenuInfoRepository$$ExternalSyntheticLambda1 mHearingDeviceStatusListener;

    @VisibleForTesting
    final ContentObserver mMenuFadeOutContentObserver;

    @VisibleForTesting
    final ContentObserver mMenuSizeContentObserver;

    @VisibleForTesting
    final ContentObserver mMenuTargetFeaturesContentObserver;
    public Position mPercentagePosition;
    public final SecureSettings mSecureSettings;
    public final MenuViewModel mSettingsContentsCallback;
    public final Executor threadExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository$4, reason: invalid class name */
    public final class AnonymousClass4 implements ComponentCallbacks {
        public /* synthetic */ MenuInfoRepository this$0;

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            int iDiff = configuration.diff(this.this$0.mConfiguration);
            if (MenuInfoRepository.DEBUG) {
                Log.d("MenuInfoRepository", "onConfigurationChanged = " + Configuration.configurationDiffToString(iDiff));
            }
            if ((iDiff & 4) != 0) {
                this.this$0.onTargetFeaturesChanged();
            }
            this.this$0.mConfiguration.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }

    static {
        DEBUG = Log.isLoggable("MenuInfoRepository", 3) || Build.IS_DEBUGGABLE;
    }

    public MenuInfoRepository(Context context, AccessibilityManager accessibilityManager, MenuViewModel menuViewModel, SecureSettings secureSettings, Executor executor, HearingAidDeviceManager hearingAidDeviceManager) {
        MenuInfoRepository$$ExternalSyntheticLambda0 menuInfoRepository$$ExternalSyntheticLambda0 = new MenuInfoRepository$$ExternalSyntheticLambda0();
        menuInfoRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mA11yServicesStateChangeListener = menuInfoRepository$$ExternalSyntheticLambda0;
        MenuInfoRepository$$ExternalSyntheticLambda1 menuInfoRepository$$ExternalSyntheticLambda1 = new MenuInfoRepository$$ExternalSyntheticLambda1();
        menuInfoRepository$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHearingDeviceStatusListener = menuInfoRepository$$ExternalSyntheticLambda1;
        Handler handler = new Handler(Looper.getMainLooper());
        this.mHandler = handler;
        final int i = 0;
        this.mMenuTargetFeaturesContentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository.1
            public final /* synthetic */ MenuInfoRepository this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        this.this$0.onTargetFeaturesChanged();
                        break;
                    case 1:
                        MenuInfoRepository menuInfoRepository = this.this$0;
                        menuInfoRepository.mSettingsContentsCallback.mSizeTypeData.setValue(Integer.valueOf(menuInfoRepository.getMenuSizeTypeFromSettings()));
                        break;
                    default:
                        MenuInfoRepository menuInfoRepository2 = this.this$0;
                        MenuViewModel menuViewModel2 = menuInfoRepository2.mSettingsContentsCallback;
                        menuViewModel2.mFadeEffectInfoData.setValue(menuInfoRepository2.getMenuFadeEffectInfo());
                        break;
                }
            }
        };
        final int i2 = 1;
        this.mMenuSizeContentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository.1
            public final /* synthetic */ MenuInfoRepository this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        this.this$0.onTargetFeaturesChanged();
                        break;
                    case 1:
                        MenuInfoRepository menuInfoRepository = this.this$0;
                        menuInfoRepository.mSettingsContentsCallback.mSizeTypeData.setValue(Integer.valueOf(menuInfoRepository.getMenuSizeTypeFromSettings()));
                        break;
                    default:
                        MenuInfoRepository menuInfoRepository2 = this.this$0;
                        MenuViewModel menuViewModel2 = menuInfoRepository2.mSettingsContentsCallback;
                        menuViewModel2.mFadeEffectInfoData.setValue(menuInfoRepository2.getMenuFadeEffectInfo());
                        break;
                }
            }
        };
        final int i3 = 2;
        this.mMenuFadeOutContentObserver = new ContentObserver(this, handler) { // from class: com.android.systemui.accessibility.floatingmenu.MenuInfoRepository.1
            public final /* synthetic */ MenuInfoRepository this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i3) {
                    case 0:
                        this.this$0.onTargetFeaturesChanged();
                        break;
                    case 1:
                        MenuInfoRepository menuInfoRepository = this.this$0;
                        menuInfoRepository.mSettingsContentsCallback.mSizeTypeData.setValue(Integer.valueOf(menuInfoRepository.getMenuSizeTypeFromSettings()));
                        break;
                    default:
                        MenuInfoRepository menuInfoRepository2 = this.this$0;
                        MenuViewModel menuViewModel2 = menuInfoRepository2.mSettingsContentsCallback;
                        menuViewModel2.mFadeEffectInfoData.setValue(menuInfoRepository2.getMenuFadeEffectInfo());
                        break;
                }
            }
        };
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mComponentCallbacks = anonymousClass4;
        this.mContext = context;
        this.mCurrentUserContext = context.createContextAsUser(UserHandle.of(secureSettings.getRealUserHandle(-2)), 0);
        this.mAccessibilityManager = accessibilityManager;
        this.mConfiguration = new Configuration(context.getResources().getConfiguration());
        this.mSettingsContentsCallback = menuViewModel;
        this.mSecureSettings = secureSettings;
        this.threadExecutor = executor;
        this.mHearingAidDeviceManager = hearingAidDeviceManager;
        this.mPercentagePosition = getStartPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MenuFadeEffectInfo getMenuFadeEffectInfo() {
        return new MenuFadeEffectInfo(this.mSecureSettings.getIntForUser("accessibility_floating_menu_fade_enabled", 1, -2) == 1, getMenuOpacityFromSettings());
    }

    private float getMenuOpacityFromSettings() {
        return this.mSecureSettings.getFloatForUser("accessibility_floating_menu_opacity", 0.55f, -2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMenuSizeTypeFromSettings() {
        return this.mSecureSettings.getIntForUser("accessibility_floating_menu_size", 0, -2);
    }

    private Position getStartPosition() {
        String string = Prefs.get(this.mCurrentUserContext).getString("AccessibilityFloatingMenuPosition", null);
        float f = this.mConfiguration.getLayoutDirection() == 1 ? 0.0f : 1.0f;
        if (TextUtils.isEmpty(string)) {
            return new Position(f, 0.77f);
        }
        TextUtils.SimpleStringSplitter simpleStringSplitter = Position.sStringCommaSplitter;
        simpleStringSplitter.setString(string);
        if (simpleStringSplitter.hasNext()) {
            return new Position(Float.parseFloat(simpleStringSplitter.next()), Float.parseFloat(simpleStringSplitter.next()));
        }
        Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Invalid Position string: ", string));
        return null;
    }

    public final void loadMenuFadeEffectInfo(MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda2) {
        menuViewModel$$ExternalSyntheticLambda2.onReady(getMenuFadeEffectInfo());
    }

    public final void loadMenuSizeType(MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda2) {
        menuViewModel$$ExternalSyntheticLambda2.onReady(Integer.valueOf(getMenuSizeTypeFromSettings()));
    }

    public final void onTargetFeaturesChanged() {
        Executor executor = this.threadExecutor;
        if (executor == null) {
            return;
        }
        MenuInfoRepository$$ExternalSyntheticLambda4 menuInfoRepository$$ExternalSyntheticLambda4 = new MenuInfoRepository$$ExternalSyntheticLambda4();
        menuInfoRepository$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(menuInfoRepository$$ExternalSyntheticLambda4);
    }
}
