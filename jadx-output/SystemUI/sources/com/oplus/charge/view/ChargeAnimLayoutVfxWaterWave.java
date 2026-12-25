package com.oplus.charge.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.oplus.charge.model.OplusChargeInfo;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.viewmodel.IChargeAnimFadeOut;
import com.oplus.charge.viewmodel.IUpdateChargingAnimCallback;
import com.oplus.charge.viewmodel.OplusChargeAnimImpl;
import com.oplus.charge.viewmodel.OplusChargeAnimImpl$fadeOutListener$1;
import com.oplus.osense.OsenseResClient;
import com.oplus.osense.info.OsenseSaRequest;
import com.oplus.vfxsdk.charge.charging.IChargingEngineControl;
import com.oplus.vfxsdk.charge.charging.VFXChargingTextureView;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChargeAnimLayoutVfxWaterWave extends FrameLayout implements IUpdateChargingAnimCallback, IChargingEngineControl {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ChargeAnimLayoutVfxWaterWave";
    private IChargeAnimFadeOut callback;
    public int chargerTechnology;
    public boolean chargingAnimFadeout;
    public boolean chargingAnimRunning;
    private View coverLayer;
    private String currentLanguage;
    private Handler handler;
    public boolean isHeatStateActive;
    public boolean isHeatStateActiveCache;
    public boolean isHideContent;
    public boolean isPauseAndReleaseMem;
    public boolean isSmartChargeSwitchOn;
    public boolean isSmartChargeSwitchOnCache;
    public boolean isWirelessCharge;
    private String languageTag;
    private ChargeLevelAndLogoView levelAndLogoView;
    private VFXChargingTextureView.ChargineType oldChargineType;
    private OsenseResClient osenseResClient;
    public boolean ringShown;
    private VFXChargingTextureView ringView;
    private final Runnable startLevelAndLogoFadeInRunnable;
    private ObjectAnimator vfxAlphaFadeinAnimation;
    public int wattage;
    public int wattageCache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public ChargeAnimLayoutVfxWaterWave(Context context, AttributeSet attributeSet) throws NumberFormatException {
        Companion.getClass();
        if (context.getResources().getConfiguration().densityDpi != 296) {
            int initialDisplayDensity = ChargeUtil.getInitialDisplayDensity();
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.densityDpi = initialDisplayDensity;
            context = context.createConfigurationContext(configuration);
        }
        super(context, attributeSet);
        this.handler = new Handler();
        this.wattageCache = -1;
        ChargeAnimLayoutVfxWaterWave$startLevelAndLogoFadeInRunnable$1 chargeAnimLayoutVfxWaterWave$startLevelAndLogoFadeInRunnable$1 = new ChargeAnimLayoutVfxWaterWave$startLevelAndLogoFadeInRunnable$1();
        chargeAnimLayoutVfxWaterWave$startLevelAndLogoFadeInRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startLevelAndLogoFadeInRunnable = chargeAnimLayoutVfxWaterWave$startLevelAndLogoFadeInRunnable$1;
        OsenseResClient osenseResClient = OsenseResClient.get(ChargeAnimLayoutVfxWaterWave.class);
        this.osenseResClient = osenseResClient;
        if (osenseResClient != null) {
            osenseResClient.osenseSetSceneAction(new OsenseSaRequest("", "OSENSE_ACTION_VFX_BOOST", StageCoordinatorExt.MIRAGE_ID_BASE));
        }
    }

    public static final void access$destroyChargingAnimLayout(ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfxWaterWave) {
        IChargeAnimFadeOut iChargeAnimFadeOut = chargeAnimLayoutVfxWaterWave.callback;
        if (iChargeAnimFadeOut != null) {
            ChargeLogUtil.i(OplusChargeAnimImpl.TAG, "onAnimFadeOut");
            ((OplusChargeAnimImpl$fadeOutListener$1) iChargeAnimFadeOut).this$0.removeView();
        }
    }

    public static final void access$startLevelAndLogoFadeIn(ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfxWaterWave) {
        if (chargeAnimLayoutVfxWaterWave.isHideContent) {
            ChargeLogUtil.i(TAG, "hideContent ,not to startLevelAndLogoFadeinAnimation");
            return;
        }
        VFXChargingTextureView vFXChargingTextureView = chargeAnimLayoutVfxWaterWave.ringView;
        if (vFXChargingTextureView != null) {
            vFXChargingTextureView.setAlpha(1.0f);
        }
        chargeAnimLayoutVfxWaterWave.ringShown = true;
        ChargeLevelAndLogoView chargeLevelAndLogoView = chargeAnimLayoutVfxWaterWave.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            if (chargeLevelAndLogoView.getVisibility() != 0 || chargeLevelAndLogoView.getAlpha() < 1.0f) {
                chargeLevelAndLogoView.startLevelAndLogoFadeinAnimation();
            }
        }
    }

    public final Boolean canAcceptLongClick() {
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView == null) {
            return null;
        }
        ChargeLogUtil.i("ChargingLevelAndLogoView", "canAcceptLongClick " + chargeLevelAndLogoView.canAcceptLongClick);
        return Boolean.valueOf(chargeLevelAndLogoView.canAcceptLongClick);
    }

    public final void hideConent() {
        this.isHideContent = true;
        this.ringShown = false;
        this.handler.removeCallbacks(this.startLevelAndLogoFadeInRunnable);
        VFXChargingTextureView vFXChargingTextureView = this.ringView;
        if (vFXChargingTextureView != null) {
            vFXChargingTextureView.setVisibility(4);
        }
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.setVisibility(4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        Configuration configuration = getResources().getConfiguration();
        configuration.getClass();
        updateConfiguration(configuration);
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onCancel() {
        OsenseResClient osenseResClient = this.osenseResClient;
        if (osenseResClient != null) {
            osenseResClient.osenseClrSceneAction(0L);
        }
        this.chargingAnimRunning = false;
        this.handler.removeCallbacks(this.startLevelAndLogoFadeInRunnable);
        this.ringShown = false;
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.startLevelAndLogoFadeoutAnimation();
        }
        if (this.chargingAnimFadeout) {
            ChargeLogUtil.i(TAG, "startFadeoutAnimation has started");
            return;
        }
        this.chargingAnimFadeout = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setInterpolator(new COUILinearInterpolator());
        ChargeAnimLayoutVfxWaterWave$startFadeoutAnimation$1 chargeAnimLayoutVfxWaterWave$startFadeoutAnimation$1 = new ChargeAnimLayoutVfxWaterWave$startFadeoutAnimation$1();
        chargeAnimLayoutVfxWaterWave$startFadeoutAnimation$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(chargeAnimLayoutVfxWaterWave$startFadeoutAnimation$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.charge.view.ChargeAnimLayoutVfxWaterWave$startFadeoutAnimation$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.this$0.chargingAnimFadeout = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.setVisibility(8);
                ChargeLevelAndLogoView chargeLevelAndLogoView2 = this.this$0.levelAndLogoView;
                if (chargeLevelAndLogoView2 != null) {
                    chargeLevelAndLogoView2.setVisibility(8);
                }
                ChargeLevelAndLogoView chargeLevelAndLogoView3 = this.this$0.levelAndLogoView;
                if (chargeLevelAndLogoView3 != null) {
                    chargeLevelAndLogoView3.setFadeinAnimating(false);
                }
                ChargeAnimLayoutVfxWaterWave chargeAnimLayoutVfxWaterWave = this.this$0;
                chargeAnimLayoutVfxWaterWave.chargingAnimFadeout = false;
                chargeAnimLayoutVfxWaterWave.levelAndLogoView = null;
                ChargeAnimLayoutVfxWaterWave.access$destroyChargingAnimLayout(this.this$0);
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public void onChargingAnimChanged(OplusChargeInfo oplusChargeInfo, boolean z) throws Resources.NotFoundException {
        this.wattage = oplusChargeInfo.getChargeWattageOrigin();
        this.isHeatStateActive = oplusChargeInfo.isHeatStateActive;
        this.isWirelessCharge = oplusChargeInfo.isWirelessCharge;
        this.chargerTechnology = oplusChargeInfo.getChargerTechnology();
        this.isSmartChargeSwitchOn = z;
        ChargeLogUtil.i(TAG, "onChargingAnimChanged oplusChargeInfo=" + oplusChargeInfo);
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.updateChargeAnim(oplusChargeInfo);
        }
        this.chargingAnimRunning = false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        ChargeLogUtil.i(TAG, "onConfigurationChanged");
        super.onConfigurationChanged(configuration);
        updateConfiguration(configuration);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ChargeLevelAndLogoView chargeLevelAndLogoView = (ChargeLevelAndLogoView) findViewById(R.id.oplus_charge_level_and_logo);
        this.levelAndLogoView = chargeLevelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.bringToFront();
        }
        this.coverLayer = findViewById(R.id.cover_layer);
        VFXChargingTextureView vFXChargingTextureView = (VFXChargingTextureView) findViewById(R.id.charging_ring_view);
        this.ringView = vFXChargingTextureView;
        if (ChargeUtil.sIsSubDisplayShow && vFXChargingTextureView != null) {
            vFXChargingTextureView.setDensityScale(0.63559324f);
        }
        VFXChargingTextureView vFXChargingTextureView2 = this.ringView;
        if (vFXChargingTextureView2 != null) {
            vFXChargingTextureView2.setChargingEngineControl(this);
        }
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onPause() {
        OsenseResClient osenseResClient = this.osenseResClient;
        if (osenseResClient != null) {
            osenseResClient.osenseClrSceneAction(0L);
        }
        this.chargingAnimRunning = false;
        this.handler.removeCallbacks(this.startLevelAndLogoFadeInRunnable);
        this.ringShown = false;
        this.isPauseAndReleaseMem = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = r5.chargingAnimRunning
            java.lang.String r1 = "ChargeAnimLayoutVfxWaterWave"
            if (r0 == 0) goto Ld
            java.lang.String r5 = "resumeChargingAnimation-return mChargingAnimRunning is true"
            com.oplus.charge.util.ChargeLogUtil.i(r1, r5)
            return
        Ld:
            r0 = 0
            r5.setVisibility(r0)
            boolean r2 = r5.isPauseAndReleaseMem
            if (r2 == 0) goto L17
            r5.isPauseAndReleaseMem = r0
        L17:
            int r2 = r5.chargerTechnology
            boolean r2 = com.oplus.charge.util.ChargeUtil.isSuperVoocCharge(r2)
            r3 = 2
            if (r2 != 0) goto L35
            boolean r2 = r5.isWirelessCharge
            int r4 = r5.chargerTechnology
            boolean r2 = com.oplus.charge.util.ChargeUtil.isWirelessVoocCharge(r4, r2)
            if (r2 == 0) goto L2b
            goto L35
        L2b:
            int r2 = r5.chargerTechnology
            if (r2 != r3) goto L32
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView$ChargineType r2 = com.oplus.vfxsdk.charge.charging.VFXChargingTextureView.ChargineType.MEDIUM
            goto L37
        L32:
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView$ChargineType r2 = com.oplus.vfxsdk.charge.charging.VFXChargingTextureView.ChargineType.LOW
            goto L37
        L35:
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView$ChargineType r2 = com.oplus.vfxsdk.charge.charging.VFXChargingTextureView.ChargineType.HIGH
        L37:
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView$ChargineType r4 = r5.oldChargineType
            if (r4 != 0) goto L43
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView r4 = r5.ringView
            if (r4 == 0) goto L4c
            r4.setChargineType(r2)
            goto L4c
        L43:
            if (r4 == r2) goto L4c
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView r4 = r5.ringView
            if (r4 == 0) goto L4c
            r4.setChargineType(r2)
        L4c:
            r5.oldChargineType = r2
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView r2 = r5.ringView
            if (r2 == 0) goto L55
            r2.setFlashEnabled(r0)
        L55:
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView r2 = r5.ringView
            r4 = 0
            if (r2 == 0) goto L5d
            r2.setRingStartOffset(r4)
        L5d:
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView r2 = r5.ringView
            if (r2 == 0) goto L64
            r2.setVisibility(r0)
        L64:
            android.content.Context r2 = r5.getContext()
            boolean r2 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r2, r0)
            if (r2 == 0) goto L79
            boolean r2 = r5.ringShown
            if (r2 != 0) goto L79
            com.oplus.vfxsdk.charge.charging.VFXChargingTextureView r2 = r5.ringView
            if (r2 == 0) goto L79
            r2.setAlpha(r4)
        L79:
            android.animation.ObjectAnimator r2 = r5.vfxAlphaFadeinAnimation
            if (r2 != 0) goto La2
            java.lang.String r2 = "startVfxFadeinAnimation"
            com.oplus.charge.util.ChargeLogUtil.i(r1, r2)
            android.view.View r2 = r5.coverLayer
            android.util.Property r4 = android.view.View.ALPHA
            float[] r3 = new float[r3]
            r3 = {x00d0: FILL_ARRAY_DATA , data: [0, 1058642330} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r4, r3)
            r3 = 1000(0x3e8, double:4.94E-321)
            r2.setDuration(r3)
            com.coui.appcompat.animation.COUILinearInterpolator r3 = new com.coui.appcompat.animation.COUILinearInterpolator
            r3.<init>()
            r2.setInterpolator(r3)
            r2.start()
            r5.vfxAlphaFadeinAnimation = r2
        La2:
            r2 = 1
            r5.chargingAnimRunning = r2
            r5.chargingAnimFadeout = r0
            int r0 = r5.wattage
            boolean r2 = r5.isHeatStateActive
            boolean r3 = r5.isSmartChargeSwitchOn
            java.lang.String r4 = "showSmartOrArcticChargeAnim"
            com.oplus.charge.util.ChargeLogUtil.i(r1, r4)
            int r1 = r5.wattageCache
            if (r1 != r0) goto Lc0
            boolean r1 = r5.isHeatStateActiveCache
            if (r1 != r2) goto Lc0
            boolean r1 = r5.isSmartChargeSwitchOnCache
            if (r1 != r3) goto Lc0
            goto Lcd
        Lc0:
            r5.wattageCache = r0
            r5.isHeatStateActiveCache = r2
            r5.isSmartChargeSwitchOnCache = r3
            com.oplus.charge.view.ChargeLevelAndLogoView r5 = r5.levelAndLogoView
            if (r5 == 0) goto Lcd
            r5.showSmartOrArcticChargeAnim(r0, r2, r3)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.charge.view.ChargeAnimLayoutVfxWaterWave.onResume():void");
    }

    public final void onRingAnimationStartedCallBack() {
        ChargeLogUtil.i(TAG, "onRingAnimationStartedCallBack");
        long j = ScrimUtil.isLowGaussianLevel(getContext(), false) ? 500L : 0L;
        this.handler.removeCallbacks(this.startLevelAndLogoFadeInRunnable);
        this.handler.postDelayed(this.startLevelAndLogoFadeInRunnable, j);
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onSingleSpeedUpCharge() throws Resources.NotFoundException {
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.changeToSpeedUpCharge();
        }
    }

    @Override // com.oplus.charge.viewmodel.IUpdateChargingAnimCallback
    public final void onUpdateLevel(int i) {
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.updateBatteryLevelView(i);
        }
    }

    public final void removeRingView() {
        this.ringView = null;
    }

    public final void setFadeOutCallback(IChargeAnimFadeOut iChargeAnimFadeOut) {
        this.callback = iChargeAnimFadeOut;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getVisibility() != i) {
            super.setVisibility(i);
        }
    }

    public final void updateConfiguration(Configuration configuration) throws Resources.NotFoundException {
        LocaleList locales = configuration.getLocales();
        Locale locale = locales.get(0);
        String languageTags = locales.toLanguageTags();
        String language = locale != null ? locale.getLanguage() : null;
        if (Intrinsics.areEqual(this.languageTag, languageTags) && Intrinsics.areEqual(this.currentLanguage, language)) {
            return;
        }
        this.languageTag = languageTags;
        this.currentLanguage = language;
        ChargeLevelAndLogoView chargeLevelAndLogoView = this.levelAndLogoView;
        if (chargeLevelAndLogoView != null) {
            chargeLevelAndLogoView.onLocaleChanged(language, languageTags, configuration.getLayoutDirection());
        }
    }
}
