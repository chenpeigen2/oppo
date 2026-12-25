package com.oplus.systemui.qs;

import android.content.Context;
import android.content.pm.UserInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Trace;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.util.AttributeSet;
import android.util.MathUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.drawable.UserIconDrawable;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.qs.TouchAnimator;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.keyguard.familymode.SystemFamilyModeObserver;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.helper.OplusQSFontHelper;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.qs.pipeline.data.repository.WellBeingAssistantRepositoryImpl;
import com.oplus.systemui.qs.utils.OplusQSDisplayModeUtils;
import com.oplus.systemui.qs.utils.SpringOverScroller;
import com.oplus.systemui.qs.widget.ConstraintSetExt;
import com.oplus.systemui.qs.widget.OplusFgsManagerController;
import com.oplus.systemui.qs.widget.OplusQSCarrierText;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplus.systemui.qs.widget.OplusQSDateView;
import com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSFooterImpl extends FrameLayout implements Dumpable {
    public static final Interpolator DATE_X_EXPAND = new PathInterpolator(0.5f, 0.0f, 1.0f, 1.0f);
    public static final Interpolator DATE_Y_EXPAND = new PathInterpolator(0.0f, 0.0f, 0.5f, 1.0f);
    public static int sClockWidth = 0;
    public static boolean sIsSettingsAppDisabled = false;
    public static final AnonymousClass1 sSettingDisableStatePolicyObserver = new AnonymousClass1();
    public int mClockBaseline;
    public OplusQSClock mClockView;
    public ViewController.OnConfigurationChangedListener mConfigListener;
    public boolean mDateExpaned;
    public TouchAnimator mDateXExpandTranslationAnimator;
    public TouchAnimator mDateYExpandTranslationAnimator;
    public View.OnClickListener mExpandClickListener;
    public boolean mExpanded;
    public float mExpansionAmount;
    public boolean mIsInSuperPowerSaveMode;
    public boolean mIsInWellBeingAssistantMode;
    public TouchAnimator mLandAllAnimator;
    public Configuration mLastConfiguration;
    public boolean mLastShowUserSwitcher;
    public int mLayoutDirection;
    public boolean mListening;
    public View mMore;
    public OplusQSFooterBackgroundProxy mMoreButtonBackgroundProxy;
    public ImageView mMoreIcon;
    public ImageView mMultiUserAvatar;
    public OplusQSMultiUserSwitch mMultiUserSwitch;
    public OplusQSFooterBackgroundProxy mMultiUserSwitchBackgroundProxy;
    public OplusFgsManagerController mOplusFgsManagerController;
    public OplusQSCarrierText mOplusQSCarrier;
    public TouchAnimator mPortAndFoldAnimator;
    public TouchAnimator mPortraitExpandAndCarrierInfoAlphaAnimator;
    public OplusQSDateView mQsDateView;
    public boolean mReloadedUserInfo;
    public Scroller mScroller;
    public FrameLayout mSettingsButton;
    public OplusQSFooterBackgroundProxy mSettingsButtonBackgroundProxy;
    public ImageView mSettingsButtonIcon;
    public ConstraintLayout mSettingsContainer;
    public boolean mShowUserSwitcher;
    public SpringOverScroller mSpringOverScroller;
    public final ConstraintSet mTmpConstraintSet;
    public final UserInfoController mUserInfoController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterImpl$2, reason: invalid class name */
    public final class AnonymousClass2 extends TouchAnimator.ListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusQSFooterImpl this$0;
        public /* synthetic */ boolean val$showUserSwitcher;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationAtStart() throws Resources.NotFoundException {
            switch (this.$r8$classId) {
                case 0:
                    OplusQSFooterImpl oplusQSFooterImpl = this.this$0;
                    boolean z = this.val$showUserSwitcher;
                    Interpolator interpolator = OplusQSFooterImpl.DATE_X_EXPAND;
                    oplusQSFooterImpl.updateActionViews(z);
                    break;
                default:
                    OplusQSFooterImpl oplusQSFooterImpl2 = this.this$0;
                    boolean z2 = this.val$showUserSwitcher;
                    Interpolator interpolator2 = OplusQSFooterImpl.DATE_X_EXPAND;
                    oplusQSFooterImpl2.updateActionViews(z2);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* renamed from: $r8$lambda$14sFidUiKQIOZGF1QIEUE-tDyiY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m10400$r8$lambda$14sFidUiKQIOZGF1QIEUEtDyiY(com.oplus.systemui.qs.OplusQSFooterImpl r8) {
        /*
            java.lang.String r0 = "showUserSwitcher: isInMultiSystem: "
            boolean r1 = r8.mIsInSuperPowerSaveMode
            r2 = 1
            java.lang.String r3 = "OplusQSFooterImpl"
            java.lang.String r4 = "QuickSettings"
            r5 = 0
            if (r1 == 0) goto L15
            java.lang.String r0 = "showUserSwitcher return false reason : mIsInSuperPowerSaveMode"
            com.oplusos.systemui.common.util.LogUtil.i(r4, r3, r0)
            goto Lc7
        L15:
            com.oplus.systemui.keyguard.familymode.SystemFamilyModeObserver$Companion r1 = com.oplus.systemui.keyguard.familymode.SystemFamilyModeObserver.Companion
            com.oplus.systemui.keyguard.familymode.SystemFamilyModeObserver r1 = r1.getInstance()
            int r1 = r1.mFamilyMode
            if (r1 != r2) goto L27
            java.lang.String r0 = "showUserSwitcher return false reason : isFamilyOpen"
            com.oplusos.systemui.common.util.LogUtil.i(r4, r3, r0)
            goto Lc7
        L27:
            com.oplus.systemui.keyguard.underagemode.UnderageModeObserver$Companion r1 = com.oplus.systemui.keyguard.underagemode.UnderageModeObserver.Companion
            com.oplus.systemui.keyguard.underagemode.UnderageModeObserver r1 = r1.getInstance()
            int r1 = r1.minorsMode
            if (r1 != r2) goto L39
            java.lang.String r0 = "showUserSwitcher return false reason : isKeyguardUnderageOpen "
            com.oplusos.systemui.common.util.LogUtil.i(r4, r3, r0)
            goto Lc7
        L39:
            int r1 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()     // Catch: java.lang.Exception -> L4d
            android.content.Context r6 = r8.mContext     // Catch: java.lang.Exception -> L4d
            int r6 = com.oplus.multiuser.OplusMultiUserManager.getStudyUserId(r6)     // Catch: java.lang.Exception -> L4d
            if (r1 != r6) goto L4f
            java.lang.String r0 = "showUserSwitcher: current User is StudyUser, ignore"
            com.oplusos.systemui.common.util.LogUtil.i(r4, r3, r0)     // Catch: java.lang.Exception -> L4d
            goto Lc7
        L4d:
            r0 = move-exception
            goto Lb5
        L4f:
            r6 = 888(0x378, float:1.244E-42)
            if (r1 != r6) goto L55
            r6 = r5
            goto L6c
        L55:
            java.lang.String r6 = "persist.sys.assert.panic.multi.user.entrance"
            boolean r6 = android.os.SystemProperties.getBoolean(r6, r5)     // Catch: java.lang.Exception -> L4d
            if (r6 == 0) goto L60
            r6 = r2
            goto L6c
        L60:
            com.oplus.content.OplusFeatureConfigManager r6 = com.oplus.content.OplusFeatureConfigManager.getInstance()     // Catch: java.lang.Exception -> L4d
            java.lang.String r7 = "oplus.software.multiuser_entry_disabled"
            boolean r6 = r6.hasFeature(r7)     // Catch: java.lang.Exception -> L4d
            r6 = r6 ^ r2
        L6c:
            if (r6 == 0) goto Lc7
            com.oplus.multiuser.OplusMultiUserManager r6 = com.oplus.multiuser.OplusMultiUserManager.getInstance()     // Catch: java.lang.Exception -> L4d
            boolean r1 = r6.isMultiSystemUserId(r1)     // Catch: java.lang.Exception -> L4d
            if (r1 != 0) goto L95
            com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch r6 = r8.mMultiUserSwitch     // Catch: java.lang.Exception -> L4d
            r6.getClass()     // Catch: java.lang.Exception -> L4d
            com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch$$ExternalSyntheticLambda1 r7 = new com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch$$ExternalSyntheticLambda1     // Catch: java.lang.Exception -> L4d
            r7.<init>()     // Catch: java.lang.Exception -> L4d
            r7.f$0 = r6     // Catch: java.lang.Exception -> L4d
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Exception -> L4d
            java.lang.Object r6 = com.android.systemui.DejankUtils.whitelistIpcs(r7)     // Catch: java.lang.Exception -> L4d
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Exception -> L4d
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Exception -> L4d
            if (r6 == 0) goto L95
            r6 = r2
            goto L96
        L95:
            r6 = r5
        L96:
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Exception -> L4d
            if (r7 == 0) goto Lb3
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4d
            r7.<init>(r0)     // Catch: java.lang.Exception -> L4d
            r7.append(r1)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = ", show: "
            r7.append(r0)     // Catch: java.lang.Exception -> L4d
            r7.append(r6)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> L4d
            com.oplusos.systemui.common.util.LogUtil.d(r4, r3, r0)     // Catch: java.lang.Exception -> L4d
        Lb3:
            r5 = r6
            goto Lc7
        Lb5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "showUserSwitcher: exception : "
            r1.<init>(r6)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.oplusos.systemui.common.util.LogUtil.w(r4, r3, r0)
        Lc7:
            r8.mShowUserSwitcher = r5
            com.oplus.systemui.qs.OplusQSFooterImpl$$ExternalSyntheticLambda1 r0 = new com.oplus.systemui.qs.OplusQSFooterImpl$$ExternalSyntheticLambda1
            r0.<init>(r2)
            r0.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSFooterImpl.m10400$r8$lambda$14sFidUiKQIOZGF1QIEUEtDyiY(com.oplus.systemui.qs.OplusQSFooterImpl):void");
    }

    public static /* synthetic */ void $r8$lambda$53o7pt4YWERqfXGw70K9I4u6WbM(OplusQSFooterImpl oplusQSFooterImpl) {
        oplusQSFooterImpl.mTmpConstraintSet.clone(oplusQSFooterImpl.mSettingsContainer);
        if (DeviceUtil.isLandscape(((FrameLayout) oplusQSFooterImpl).mContext)) {
            QSFeatureOption.INSTANCE.getClass();
            if (!QSFeatureOption.isSupportMyDevice()) {
                oplusQSFooterImpl.updateQsMoreButton(((FrameLayout) oplusQSFooterImpl).mContext.getResources(), OplusQSSmallSpaceController.isSmallSpace(((FrameLayout) oplusQSFooterImpl).mContext) && OplusQSDisplayModeUtils.isBigDisplayMode(((FrameLayout) oplusQSFooterImpl).mContext));
            }
        }
        oplusQSFooterImpl.mTmpConstraintSet.applyTo(oplusQSFooterImpl.mSettingsContainer);
    }

    public OplusQSFooterImpl(Context context, AttributeSet attributeSet, UserInfoController userInfoController) {
        super(context, attributeSet);
        this.mClockBaseline = 0;
        this.mTmpConstraintSet = new ConstraintSet();
        this.mUserInfoController = userInfoController;
        this.mLayoutDirection = getLayoutDirection();
    }

    private float getFontScale() {
        return ((OplusQSFontHelper.getInstance(((FrameLayout) this).mContext).getAdapterTextSizeSp(2) / 13.0f) + MathUtils.min(Resources.getSystem().getConfiguration().fontScale, 1.6f)) - 1.0f;
    }

    @Override // android.view.View
    public final void computeScroll() {
        QSFragmentHelper.getInstance().computeScroll(this, this.mSpringOverScroller);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void createAndUpdateExpandAnimators(boolean r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSFooterImpl.createAndUpdateExpandAnimators(boolean):void");
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("OplusQSFooterImpl: ", "    mExpanded: ", printWriter), this.mExpanded, printWriter, "    mExpansionAmount: "), this.mExpansionAmount, printWriter, "    translationX of mClockView: ");
        OplusQSClock oplusQSClock = this.mClockView;
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM, oplusQSClock == null ? 0.0f : oplusQSClock.getTranslationX(), printWriter, "    translationY of mClockView: ");
        OplusQSClock oplusQSClock2 = this.mClockView;
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM2, oplusQSClock2 == null ? 0.0f : oplusQSClock2.getTranslationY(), printWriter, "    translationX of mQsDateView: ");
        OplusQSDateView oplusQSDateView = this.mQsDateView;
        StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM3, oplusQSDateView == null ? 0.0f : oplusQSDateView.getTranslationX(), printWriter, "    translationY of mQsDateView: ");
        OplusQSDateView oplusQSDateView2 = this.mQsDateView;
        StringBuilder sbM5 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM4, oplusQSDateView2 == null ? 0.0f : oplusQSDateView2.getTranslationY(), printWriter, "    width of mSettingsButton: ");
        FrameLayout frameLayout = this.mSettingsButton;
        StringBuilder sbM6 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM5, frameLayout == null ? 0 : frameLayout.getWidth(), printWriter, "    translationX of mSettingsButton: ");
        FrameLayout frameLayout2 = this.mSettingsButton;
        StringBuilder sbM7 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM6, frameLayout2 == null ? 0.0f : frameLayout2.getTranslationX(), printWriter, "    width of mMultiUserSwitch: ");
        OplusQSMultiUserSwitch oplusQSMultiUserSwitch = this.mMultiUserSwitch;
        StringBuilder sbM8 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM7, oplusQSMultiUserSwitch != null ? oplusQSMultiUserSwitch.getWidth() : 0, printWriter, "    translationX of mMultiUserSwitch: ");
        OplusQSMultiUserSwitch oplusQSMultiUserSwitch2 = this.mMultiUserSwitch;
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(sbM8, oplusQSMultiUserSwitch2 != null ? oplusQSMultiUserSwitch2.getTranslationX() : 0.0f, printWriter, "    mShowUserSwitcher: "), this.mShowUserSwitcher, printWriter, "    mIsInSuperPowerSaveMode : "), this.mIsInSuperPowerSaveMode, printWriter);
    }

    public boolean getExpanded() {
        return this.mExpanded;
    }

    public Scroller getScroller() {
        return this.mScroller;
    }

    public SpringOverScroller getSpringOverScroller() {
        return this.mSpringOverScroller;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        Trace.traceBegin(8L, "$TAG-onConfigurationChanged");
        super.onConfigurationChanged(configuration);
        updateDeviceState();
        StringBuilder sb = new StringBuilder("[onConfigurationChanged]: mExpanded: ");
        sb.append(this.mExpanded);
        sb.append(", newConfig: ");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(configuration.orientation, LogUtil.TAG_QS, "OplusQSFooterImpl", sb);
        this.mLastConfiguration = configuration;
        updateResources$11();
        ViewController.OnConfigurationChangedListener onConfigurationChangedListener = this.mConfigListener;
        if (onConfigurationChangedListener != null) {
            onConfigurationChangedListener.onConfigurationChange(configuration);
        }
        Trace.traceEnd(8L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SystemFamilyModeObserver.Companion.getInstance().unregister(((FrameLayout) this).mContext);
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        LogUtil.i(LogUtil.TAG_QS, "OplusQSFooterImpl", "initViews");
        OplusDevicepolicyManager oplusDevicepolicyManager = OplusDevicepolicyManager.getInstance();
        if (oplusDevicepolicyManager != null) {
            AnonymousClass1 anonymousClass1 = sSettingDisableStatePolicyObserver;
            oplusDevicepolicyManager.unregisterOplusDevicePolicyObserver(anonymousClass1);
            oplusDevicepolicyManager.registerOplusDevicepolicyObserver("setting_application_disable_state", anonymousClass1);
            sIsSettingsAppDisabled = oplusDevicepolicyManager.getBoolean("setting_application_disable_state", 1, false);
        }
        SystemFamilyModeObserver.Companion.getInstance().register(((FrameLayout) this).mContext, false);
        updateDeviceState();
        this.mSettingsContainer = (ConstraintLayout) findViewById(R.id.settings_button_container);
        this.mMore = findViewById(R.id.more_button);
        this.mMoreIcon = (ImageView) findViewById(R.id.more_button_icon);
        this.mSettingsButtonIcon = (ImageView) findViewById(R.id.settings_button_icon);
        this.mSettingsButton = (FrameLayout) findViewById(R.id.settings_button);
        this.mMultiUserSwitch = (OplusQSMultiUserSwitch) findViewById(R.id.multi_user_switch);
        this.mMultiUserAvatar = (ImageView) findViewById(R.id.multi_user_avatar);
        this.mClockView = (OplusQSClock) findViewById(R.id.qs_footer_clock);
        this.mQsDateView = (OplusQSDateView) findViewById(R.id.oplus_date);
        OplusQSCarrierText oplusQSCarrierText = (OplusQSCarrierText) findViewById(R.id.qs_footer_carrier_text);
        this.mOplusQSCarrier = oplusQSCarrierText;
        oplusQSCarrierText.setMaxWidth(getResources().getDimensionPixelSize(R.dimen.qs_footer_carrier_width));
        OplusQSClock oplusQSClock = this.mClockView;
        OplusQSFooterImpl$$ExternalSyntheticLambda0 oplusQSFooterImpl$$ExternalSyntheticLambda0 = new OplusQSFooterImpl$$ExternalSyntheticLambda0();
        oplusQSFooterImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oplusQSClock.addOnLayoutChangeListener(oplusQSFooterImpl$$ExternalSyntheticLambda0);
        float dimension = getResources().getDimension(R.dimen.oplus_std_qs_btn_corner);
        this.mMoreButtonBackgroundProxy = new OplusQSFooterBackgroundProxy(this.mMore, null, dimension);
        this.mSettingsButtonBackgroundProxy = new OplusQSFooterBackgroundProxy(this.mSettingsButton, null, dimension);
        this.mMultiUserSwitchBackgroundProxy = new OplusQSFooterBackgroundProxy(this.mMultiUserSwitch, null, dimension);
        this.mSpringOverScroller = new SpringOverScroller(((FrameLayout) this).mContext);
        this.mScroller = new Scroller(((FrameLayout) this).mContext);
        View view = this.mMore;
        if (view != null) {
            view.bringToFront();
        }
        FrameLayout frameLayout = this.mSettingsButton;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        OplusQSMultiUserSwitch oplusQSMultiUserSwitch = this.mMultiUserSwitch;
        if (oplusQSMultiUserSwitch != null) {
            oplusQSMultiUserSwitch.bringToFront();
        }
        createAndUpdateExpandAnimators(false);
        updateResources$11();
        setImportantForAccessibility(1);
        refreshFooterButtonBackground();
        refreshFooterButtonIconColor();
        updateTextColor(QsColorUtil.getQsColorState());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) throws Resources.NotFoundException {
        super.onRtlPropertiesChanged(i);
        if (this.mLayoutDirection != i) {
            this.mLayoutDirection = i;
            updateResources$11();
        }
    }

    public final void onUserInfoChanged(Drawable drawable) {
        UserInfo userInfo;
        if (drawable == null) {
            if (this.mReloadedUserInfo) {
                return;
            }
            ((UserInfoControllerImpl) this.mUserInfoController).reloadUserInfo();
            this.mReloadedUserInfo = true;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSFooterImpl", "failed to get user info, try again");
                return;
            }
            return;
        }
        ColorFilter colorFilter = drawable.getColorFilter();
        Drawable drawableMutate = drawable.getConstantState().newDrawable(((FrameLayout) this).mContext.getResources()).mutate();
        try {
            userInfo = ((UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class)).getUserInfo();
        } catch (NoSuchElementException unused) {
            LogUtil.e(LogUtil.TAG_QS, "OplusQSFooterImpl", "onUserInfoChanged NoSuchElementException");
            userInfo = null;
        }
        if (userInfo != null && userInfo.isGuest() && !(drawableMutate instanceof UserIconDrawable)) {
            drawableMutate.setColorFilter(((FrameLayout) this).mContext.getResources().getColor(R.color.status_bar_qs_user_icon_default_gray, null), PorterDuff.Mode.XOR);
        } else if ((drawableMutate instanceof UserIconDrawable) || !(colorFilter instanceof PorterDuffColorFilter)) {
            drawableMutate.setColorFilter(-1, PorterDuff.Mode.DST_IN);
        } else {
            drawableMutate.setColorFilter(((PorterDuffColorFilter) colorFilter).getColor(), PorterDuff.Mode.DST_IN);
        }
        drawableMutate.setBounds(0, 0, drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight());
        ThreadManager threadManager = ThreadManager.getInstance();
        OplusQSFooterImpl$$ExternalSyntheticLambda4 oplusQSFooterImpl$$ExternalSyntheticLambda4 = new OplusQSFooterImpl$$ExternalSyntheticLambda4();
        oplusQSFooterImpl$$ExternalSyntheticLambda4.f$0 = this;
        oplusQSFooterImpl$$ExternalSyntheticLambda4.f$1 = drawableMutate;
        VarHandle.storeStoreFence();
        threadManager.postInThread(oplusQSFooterImpl$$ExternalSyntheticLambda4);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        View.OnClickListener onClickListener;
        if (i != 262144 || (onClickListener = this.mExpandClickListener) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        onClickListener.onClick(null);
        return true;
    }

    public final void refreshFooterButtonBackground() {
        QsColorUtil.INSTANCE.getClass();
        if (QsColorUtil.isSuperPowerSaveState) {
            return;
        }
        OplusQSFooterBackgroundProxy oplusQSFooterBackgroundProxy = this.mMoreButtonBackgroundProxy;
        if (oplusQSFooterBackgroundProxy != null) {
            oplusQSFooterBackgroundProxy.refreshViewBackground();
        }
        OplusQSFooterBackgroundProxy oplusQSFooterBackgroundProxy2 = this.mSettingsButtonBackgroundProxy;
        if (oplusQSFooterBackgroundProxy2 != null) {
            oplusQSFooterBackgroundProxy2.refreshViewBackground();
        }
        OplusQSFooterBackgroundProxy oplusQSFooterBackgroundProxy3 = this.mMultiUserSwitchBackgroundProxy;
        if (oplusQSFooterBackgroundProxy3 != null) {
            oplusQSFooterBackgroundProxy3.refreshViewBackground();
        }
    }

    public final void refreshFooterButtonIconColor() {
        QsColorUtil.INSTANCE.getClass();
        if (QsColorUtil.isSuperPowerSaveState) {
            return;
        }
        StateFlow stateFlow = StdQSResPool.tileIconColorState;
        if (stateFlow.getValue() != null) {
            ColorStateList colorStateList = ((TileIconColorState) stateFlow.getValue()).getColorStateList(null);
            this.mMoreIcon.setImageTintList(colorStateList);
            this.mSettingsButtonIcon.setImageTintList(colorStateList);
            this.mMultiUserAvatar.setImageTintList(colorStateList);
        }
    }

    public void setClockBaseline(int i) {
        this.mClockBaseline = i;
    }

    public void setConfigurationChangeListener(ViewController.OnConfigurationChangedListener onConfigurationChangedListener) {
        this.mConfigListener = onConfigurationChangedListener;
    }

    public void setExpandClickListener(View.OnClickListener onClickListener) {
        this.mExpandClickListener = onClickListener;
    }

    public void setExpanded(boolean z) throws Resources.NotFoundException {
        if (this.mExpanded != z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setExpanded expanded =", LogUtil.TAG_QS, "OplusQSFooterImpl", z);
            this.mExpanded = z;
            updateUi();
        }
    }

    public void setExpansion(float f) {
        this.mExpansionAmount = f;
        updateExpand(f);
    }

    public void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "OplusQSFooterImpl", KeyguardLogger$$ExternalSyntheticOutline0.m(new StringBuilder("setListening mListening="), this.mListening, " listening=", z));
        }
        this.mListening = z;
        if (z) {
            SuperPowerSaveRepositoryImpl.Companion.getClass();
            this.mIsInSuperPowerSaveMode = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
            updateEverything();
        }
        this.mOplusQSCarrier.setListening(z);
    }

    public void setOplusFgsManagerController(OplusFgsManagerController oplusFgsManagerController) {
        this.mOplusFgsManagerController = oplusFgsManagerController;
    }

    public void setShowPoPWindows(boolean z) {
        this.mTmpConstraintSet.clone(this.mSettingsContainer);
        this.mTmpConstraintSet.applyTo(this.mSettingsContainer);
    }

    public void setUserInterator(UserSwitcherInteractor userSwitcherInteractor) {
        this.mMultiUserSwitch.setUserInteractor(userSwitcherInteractor);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateActionViews(boolean r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSFooterImpl.updateActionViews(boolean):void");
    }

    public final void updateDeviceState() {
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        this.mIsInSuperPowerSaveMode = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusQSFooterImpl", new StringBuilder("updateDeviceState mIsInSuperPowerSaveMode= "), this.mIsInSuperPowerSaveMode);
        WellBeingAssistantRepositoryImpl.Companion.getClass();
        this.mIsInWellBeingAssistantMode = WellBeingAssistantRepositoryImpl.isWellBeingAssistantState;
    }

    public final void updateEverything() {
        Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
        OplusQSFooterImpl$$ExternalSyntheticLambda1 oplusQSFooterImpl$$ExternalSyntheticLambda1 = new OplusQSFooterImpl$$ExternalSyntheticLambda1(0);
        oplusQSFooterImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(oplusQSFooterImpl$$ExternalSyntheticLambda1);
    }

    public final void updateExpand(float f) {
        Configuration configuration;
        if (Float.isNaN(f)) {
            return;
        }
        if (DeviceUtil.isLandscape(((FrameLayout) this).mContext)) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet() && !DeviceUtil.shouldUseLargeFoldConfig(getResources())) {
                if (this.mDateExpaned) {
                    this.mDateXExpandTranslationAnimator.setPosition(0.0f);
                    this.mDateYExpandTranslationAnimator.setPosition(0.0f);
                    this.mDateExpaned = false;
                }
                this.mLandAllAnimator.setPosition(f);
                return;
            }
        }
        if (LogUtil.getNormalDebug()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet() && (configuration = this.mLastConfiguration) != null && configuration.orientation == 2) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "OplusQSFooterImpl", "updateExpand in landscape fraction=" + f);
            }
        }
        this.mPortAndFoldAnimator.setPosition(f);
        this.mPortraitExpandAndCarrierInfoAlphaAnimator.setPosition(f);
        this.mDateXExpandTranslationAnimator.setPosition(f);
        this.mDateYExpandTranslationAnimator.setPosition(f);
        this.mDateExpaned = f == 1.0f;
    }

    public final boolean updateQsCarrierText() {
        boolean zUpdateVisibility = ConstraintSetExt.updateVisibility(this.mTmpConstraintSet, this.mOplusQSCarrier.getId(), (this.mExpanded && !this.mIsInSuperPowerSaveMode && !this.mIsInWellBeingAssistantMode) & ((!DeviceUtil.isLandscape(((FrameLayout) this).mContext) || DeviceUtil.shouldUseLargeFoldConfig(getResources())) && !QSFeatureOption.INSTANCE.isVirtualCommConsumerDevice(((FrameLayout) this).mContext)) ? 0 : 4);
        if (!DeviceUtil.isLandscape(((FrameLayout) this).mContext) || DeviceUtil.shouldUseLargeFoldConfig(getResources())) {
            return zUpdateVisibility;
        }
        return ConstraintSetExt.updateTranslationY(this.mTmpConstraintSet, this.mOplusQSCarrier.getId(), 0.0f) | zUpdateVisibility | ConstraintSetExt.updateTranslationX(this.mTmpConstraintSet, this.mOplusQSCarrier.getId(), 0.0f);
    }

    public final boolean updateQsClockView() {
        boolean zUpdateTranslationX = (!DeviceUtil.isLandscape(((FrameLayout) this).mContext) || DeviceUtil.shouldUseLargeFoldConfig(getResources())) ? false : ConstraintSetExt.updateTranslationX(this.mTmpConstraintSet, this.mClockView.getId(), 0.0f) | ConstraintSetExt.updateTranslationY(this.mTmpConstraintSet, this.mClockView.getId(), 0.0f) | ConstraintSetExt.updateScaleX(this.mTmpConstraintSet, this.mClockView.getId(), getFontScale()) | ConstraintSetExt.updateScaleY(this.mTmpConstraintSet, this.mClockView.getId(), getFontScale());
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("updateQsClockView isLandscape = ");
            sb.append(DeviceUtil.isLandscape(((FrameLayout) this).mContext));
            sb.append(", shouldUseLargeFoldConfig = ");
            sb.append(DeviceUtil.shouldUseLargeFoldConfig(getResources()));
            sb.append(", updated = ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "OplusQSFooterImpl", sb, zUpdateTranslationX);
        }
        return zUpdateTranslationX;
    }

    public final void updateQsDateView() throws Resources.NotFoundException {
        boolean zIsLandscape = DeviceUtil.isLandscape(((FrameLayout) this).mContext);
        boolean zShouldUseLargeFoldConfig = DeviceUtil.shouldUseLargeFoldConfig(getResources());
        boolean zUpdateTranslationX = false;
        if (zIsLandscape && !zShouldUseLargeFoldConfig) {
            this.mDateExpaned = false;
            zUpdateTranslationX = ConstraintSetExt.updateTranslationX(this.mTmpConstraintSet, this.mQsDateView.getId(), 0.0f) | ConstraintSetExt.updateTranslationY(this.mTmpConstraintSet, this.mQsDateView.getId(), 0.0f);
        }
        boolean zUpdateConstrainWidth = zUpdateTranslationX | ConstraintSetExt.updateConstrainWidth(this.mTmpConstraintSet, this.mQsDateView.getId(), getResources().getDimensionPixelSize(R.dimen.qs_footer_date_width));
        int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_footer_date_margin_end);
        if (!zIsLandscape || zShouldUseLargeFoldConfig) {
            ConstraintSetExt.updateEndSideConnect(this.mTmpConstraintSet, this.mQsDateView.getId(), -1, 6, Integer.valueOf(dimensionPixelSize));
        } else {
            boolean z = this.mShowUserSwitcher;
            ConstraintSet constraintSet = this.mTmpConstraintSet;
            OplusQSDateView oplusQSDateView = this.mQsDateView;
            if (z) {
                ConstraintSetExt.updateEndSideConnect(constraintSet, oplusQSDateView.getId(), R.id.multi_user_switch, 6, Integer.valueOf(dimensionPixelSize));
            } else {
                ConstraintSetExt.updateEndSideConnect(constraintSet, oplusQSDateView.getId(), R.id.settings_button, 6, Integer.valueOf(dimensionPixelSize));
            }
        }
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "OplusQSFooterImpl", TextFieldImplKt$$ExternalSyntheticOutline0.m("updateQsDateView isLandscape = ", ", shouldUseLargeFoldConfig = ", ", updated = ", zIsLandscape, zShouldUseLargeFoldConfig), zUpdateConstrainWidth);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateQsMoreButton(android.content.res.Resources r7, boolean r8) {
        /*
            r6 = this;
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportMyDevice()
            android.content.Context r1 = r6.mContext
            android.content.res.Resources r1 = r1.getResources()
            boolean r1 = com.android.systemui.util.LargeScreenUtils.shouldUseSplitNotificationShade(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L20
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r1 == 0) goto L1e
            goto L20
        L1e:
            r1 = r3
            goto L21
        L20:
            r1 = r2
        L21:
            com.oplus.systemui.qs.widget.OplusFgsManagerController r4 = r6.mOplusFgsManagerController
            boolean r4 = r4.isFgsShow()
            int r5 = com.android.systemui.oplusutils.OsBinderCacheUtils.getCurrentUserId()
            if (r5 != 0) goto L38
            com.oplusos.systemui.common.feature.QSFeatureOption r5 = com.oplusos.systemui.common.feature.QSFeatureOption.INSTANCE
            r5.getClass()
            boolean r5 = com.oplusos.systemui.common.feature.QSFeatureOption.isMediaShowSupport
            if (r5 != 0) goto L38
            r5 = r2
            goto L39
        L38:
            r5 = r3
        L39:
            if (r0 != 0) goto L43
            if (r1 != 0) goto L43
            if (r4 != 0) goto L43
            if (r5 == 0) goto L42
            goto L43
        L42:
            r2 = r3
        L43:
            if (r8 == 0) goto L4d
            r8 = 2131171933(0x7f071a5d, float:1.7958267E38)
            int r7 = r7.getDimensionPixelSize(r8)
            goto L54
        L4d:
            r8 = 2131171932(0x7f071a5c, float:1.7958265E38)
            int r7 = r7.getDimensionPixelSize(r8)
        L54:
            androidx.constraintlayout.widget.ConstraintSet r8 = r6.mTmpConstraintSet
            android.view.View r0 = r6.mMore
            int r0 = r0.getId()
            boolean r8 = com.oplus.systemui.qs.widget.ConstraintSetExt.updateConstrainWidth(r8, r0, r7)
            androidx.constraintlayout.widget.ConstraintSet r0 = r6.mTmpConstraintSet
            android.view.View r1 = r6.mMore
            int r1 = r1.getId()
            boolean r7 = com.oplus.systemui.qs.widget.ConstraintSetExt.updateConstrainHeight(r0, r1, r7)
            r7 = r7 | r8
            androidx.constraintlayout.widget.ConstraintSet r8 = r6.mTmpConstraintSet
            android.view.View r0 = r6.mMore
            int r0 = r0.getId()
            boolean r1 = r6.mExpanded
            if (r1 == 0) goto L84
            if (r2 == 0) goto L84
            boolean r1 = r6.mIsInSuperPowerSaveMode
            if (r1 != 0) goto L84
            boolean r1 = r6.mIsInWellBeingAssistantMode
            if (r1 != 0) goto L84
            goto L86
        L84:
            r3 = 8
        L86:
            boolean r8 = com.oplus.systemui.qs.widget.ConstraintSetExt.updateVisibility(r8, r0, r3)
            r7 = r7 | r8
            android.content.Context r8 = r6.mContext
            boolean r8 = com.oplusos.systemui.common.utils.DeviceUtil.isLandscape(r8)
            if (r8 == 0) goto Lb9
            android.content.res.Resources r8 = r6.getResources()
            boolean r8 = com.oplusos.systemui.common.utils.DeviceUtil.shouldUseLargeFoldConfig(r8)
            if (r8 != 0) goto Lb9
            androidx.constraintlayout.widget.ConstraintSet r8 = r6.mTmpConstraintSet
            android.view.View r0 = r6.mMore
            int r0 = r0.getId()
            r1 = 0
            boolean r8 = com.oplus.systemui.qs.widget.ConstraintSetExt.updateTranslationX(r8, r0, r1)
            r7 = r7 | r8
            androidx.constraintlayout.widget.ConstraintSet r8 = r6.mTmpConstraintSet
            android.view.View r6 = r6.mMore
            int r6 = r6.getId()
            boolean r6 = com.oplus.systemui.qs.widget.ConstraintSetExt.updateTranslationY(r8, r6, r1)
            r6 = r6 | r7
            return r6
        Lb9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSFooterImpl.updateQsMoreButton(android.content.res.Resources, boolean):boolean");
    }

    public final void updateResources$11() throws Resources.NotFoundException {
        if (!LargeScreenUtils.shouldUseSplitNotificationShade(((FrameLayout) this).mContext.getResources()) && this.mExpansionAmount == 0.0f) {
            QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
            qSFragmentHelper.onFractionUpdated(qSFragmentHelper.mConverFraction, false);
        }
        Resources resources = ((FrameLayout) this).mContext.getResources();
        this.mTmpConstraintSet.clone(this.mSettingsContainer);
        ((FrameLayout.LayoutParams) this.mSettingsContainer.getLayoutParams()).height = resources.getDimensionPixelSize(R.dimen.qs_footer_expand_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.qs_footer_side_padding);
        this.mSettingsContainer.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        updateQsClockView();
        updateQsDateView();
        updateQsCarrierText();
        updateEverything();
        this.mTmpConstraintSet.applyTo(this.mSettingsContainer);
    }

    public final void updateTextColor(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateTextColor qsColorState: ", " mContext:");
        sbM.append(((FrameLayout) this).mContext);
        LogUtil.i(LogUtil.TAG_QS, "OplusQSFooterImpl", sbM.toString());
        boolean zIsTextNeedUseLightColorWhenLight = QsColorUtil.isTextNeedUseLightColorWhenLight(((FrameLayout) this).mContext, i);
        OplusQSDateView oplusQSDateView = this.mQsDateView;
        if (!zIsTextNeedUseLightColorWhenLight) {
            oplusQSDateView.setTextColor(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_footer_text_color));
            this.mClockView.setTextColor(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_footer_text_color));
            this.mOplusQSCarrier.setTextColor(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_footer_text_color));
            this.mMoreIcon.setImageTintList(ColorStateList.valueOf(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_footer_edit_button_selector_color)));
            this.mSettingsButtonIcon.setImageTintList(ColorStateList.valueOf(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_setting_icon_color)));
            return;
        }
        int i2 = QsColorUtil.CARRIER_TEXT_LIGHT_COLOR;
        oplusQSDateView.setTextColor(i2);
        this.mClockView.setTextColor(i2);
        this.mOplusQSCarrier.setTextColor(i2);
        this.mMoreIcon.setImageTintList(ColorStateList.valueOf(i2));
        this.mSettingsButtonIcon.setImageTintList(ColorStateList.valueOf(i2));
    }

    public final void updateUi() throws Resources.NotFoundException {
        StringBuilder sb = new StringBuilder("updateUi showUserSwitcher = ");
        sb.append(this.mShowUserSwitcher);
        sb.append(" mExpanded = ");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusQSFooterImpl", sb, this.mExpanded);
        setClickable(false);
        updateActionViews(this.mShowUserSwitcher);
        View view = this.mMore;
        if (view != null) {
            view.bringToFront();
        }
        FrameLayout frameLayout = this.mSettingsButton;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        OplusQSMultiUserSwitch oplusQSMultiUserSwitch = this.mMultiUserSwitch;
        if (oplusQSMultiUserSwitch != null) {
            oplusQSMultiUserSwitch.bringToFront();
        }
        updateDeviceState();
        this.mSettingsButton.setVisibility((this.mIsInSuperPowerSaveMode || sIsSettingsAppDisabled || this.mIsInWellBeingAssistantMode) ? 4 : 0);
        this.mSettingsButton.setClickable((this.mIsInSuperPowerSaveMode || this.mIsInWellBeingAssistantMode) ? false : true);
        boolean z = this.mExpanded;
        OplusQSMultiUserSwitch oplusQSMultiUserSwitch2 = this.mMultiUserSwitch;
        if (oplusQSMultiUserSwitch2 != null) {
            oplusQSMultiUserSwitch2.setClickable(z);
        }
        this.mMore.setClickable(z);
        if (sIsSettingsAppDisabled) {
            this.mSettingsButton.setClickable(false);
        }
        OplusQSClock oplusQSClock = this.mClockView;
        oplusQSClock.setClickable((oplusQSClock.getVisibility() != 0 || this.mIsInSuperPowerSaveMode || this.mIsInWellBeingAssistantMode) ? false : true);
        this.mQsDateView.setClickable((this.mIsInSuperPowerSaveMode || this.mIsInWellBeingAssistantMode) ? false : true);
        this.mQsDateView.setSelected(true);
        this.mTmpConstraintSet.clone(this.mSettingsContainer);
        if (updateQsCarrierText()) {
            this.mTmpConstraintSet.applyTo(this.mSettingsContainer);
        }
        OplusQSCarrierText oplusQSCarrierText = this.mOplusQSCarrier;
        oplusQSCarrierText.setClickable(oplusQSCarrierText.getVisibility() == 0);
        createAndUpdateExpandAnimators(this.mShowUserSwitcher);
        updateExpand(this.mExpansionAmount);
        if (this.mLastShowUserSwitcher != this.mShowUserSwitcher) {
            updateQsDateView();
            this.mTmpConstraintSet.applyTo(this.mSettingsContainer);
            this.mLastShowUserSwitcher = this.mShowUserSwitcher;
        }
    }

    public OplusQSFooterImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, (UserInfoController) DependencyEx.sDependency.getDependency(UserInfoController.class));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusDevicepolicyManager.OplusDevicePolicyObserver {
        public final void onOplusDevicePolicyUpdate(String str, List list) {
            OplusQSFooterImpl.sIsSettingsAppDisabled = OplusDevicepolicyManager.getInstance().getBoolean("setting_application_disable_state", 1, false);
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusQSFooterImpl", new StringBuilder("onOplusDevicePolicyUpdate sIsSettingsAppDisabled: "), OplusQSFooterImpl.sIsSettingsAppDisabled);
        }

        public final void onOplusDevicePolicyUpdate(String str, String str2) {
            OplusQSFooterImpl.sIsSettingsAppDisabled = OplusDevicepolicyManager.getInstance().getBoolean("setting_application_disable_state", 1, false);
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusQSFooterImpl", new StringBuilder("onOplusDevicePolicyUpdate sIsSettingsAppDisabled: "), OplusQSFooterImpl.sIsSettingsAppDisabled);
        }
    }
}
