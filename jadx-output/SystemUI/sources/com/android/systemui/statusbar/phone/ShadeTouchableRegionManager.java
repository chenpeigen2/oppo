package com.android.systemui.statusbar.phone;

import android.R;
import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.JavaAdapter;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Provider;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeTouchableRegionManager implements Dumpable {
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final Context mContext;
    public int mDisplayCutoutTouchableRegionSize;
    public final HeadsUpManager mHeadsUpManager;
    public View mNotificationPanelView;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public View mNotificationShadeWindowView;
    public final ShadeTouchableRegionManager$$ExternalSyntheticLambda4 mOnComputeInternalInsetsListener;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public int mStatusBarHeight;
    public final UnlockedScreenOffAnimationController mUnlockedScreenOffAnimationController;
    public boolean mIsAnyShadeExpanded = false;
    public final boolean mIsSceneGone = false;
    public boolean mShouldAdjustInsets = false;
    public boolean mForceCollapsedUntilLayout = false;
    public Boolean mCommunalVisible = Boolean.FALSE;
    public final Region mTouchableRegion = new Region();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ ShadeTouchableRegionManager this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            this.this$0.initResources$1();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            this.this$0.initResources$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements OnHeadsUpChangedListener {
        public /* synthetic */ ShadeTouchableRegionManager this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinnedModeChanged(boolean z) {
            if (Log.isLoggable("TouchableRegionManager", 5)) {
                Log.w("TouchableRegionManager", "onHeadsUpPinnedModeChanged");
            }
            this.this$0.updateTouchableRegion();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 implements View.OnLayoutChangeListener {
        public /* synthetic */ ShadeTouchableRegionManager this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.this$0.mNotificationPanelView.isVisibleToUser()) {
                return;
            }
            this.this$0.mNotificationPanelView.removeOnLayoutChangeListener(this);
            ShadeTouchableRegionManager shadeTouchableRegionManager = this.this$0;
            shadeTouchableRegionManager.mForceCollapsedUntilLayout = false;
            shadeTouchableRegionManager.updateTouchableRegion();
        }
    }

    public ShadeTouchableRegionManager(Context context, NotificationShadeWindowController notificationShadeWindowController, ConfigurationController configurationController, HeadsUpManager headsUpManager, ShadeInteractor shadeInteractor, Provider provider, JavaAdapter javaAdapter, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, CommunalSceneInteractor communalSceneInteractor, Provider provider2, Provider provider3) {
        this.mContext = context;
        initResources$1();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        this.mHeadsUpManager = headsUpManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        headsUpManager.addListener(anonymousClass2);
        ShadeTouchableRegionManager$$ExternalSyntheticLambda0 shadeTouchableRegionManager$$ExternalSyntheticLambda0 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda0();
        shadeTouchableRegionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        headsUpManager.addHeadsUpPhoneListener(shadeTouchableRegionManager$$ExternalSyntheticLambda0);
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        ShadeTouchableRegionManager$$ExternalSyntheticLambda1 shadeTouchableRegionManager$$ExternalSyntheticLambda1 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda1();
        shadeTouchableRegionManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        notificationShadeWindowController.setForcePluginOpenListener(shadeTouchableRegionManager$$ExternalSyntheticLambda1);
        this.mUnlockedScreenOffAnimationController = unlockedScreenOffAnimationController;
        StateFlow stateFlowIsAnyExpanded = shadeInteractor.isAnyExpanded();
        ShadeTouchableRegionManager$$ExternalSyntheticLambda2 shadeTouchableRegionManager$$ExternalSyntheticLambda2 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda2(0);
        shadeTouchableRegionManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(stateFlowIsAnyExpanded, shadeTouchableRegionManager$$ExternalSyntheticLambda2);
        StateFlow stateFlowIsCommunalVisible = communalSceneInteractor.isCommunalVisible();
        ShadeTouchableRegionManager$$ExternalSyntheticLambda2 shadeTouchableRegionManager$$ExternalSyntheticLambda22 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda2(1);
        shadeTouchableRegionManager$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(stateFlowIsCommunalVisible, shadeTouchableRegionManager$$ExternalSyntheticLambda22);
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        ShadeTouchableRegionManager$$ExternalSyntheticLambda4 shadeTouchableRegionManager$$ExternalSyntheticLambda4 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda4();
        shadeTouchableRegionManager$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnComputeInternalInsetsListener = shadeTouchableRegionManager$$ExternalSyntheticLambda4;
    }

    public final Region calculateTouchableRegion() {
        Region touchableRegion = this.mHeadsUpManager.getTouchableRegion();
        Region region = this.mTouchableRegion;
        if (touchableRegion != null) {
            region.set(touchableRegion);
        } else {
            region.set(0, 0, this.mNotificationShadeWindowView.getWidth(), this.mStatusBarHeight);
            updateRegionForNotch(this.mTouchableRegion);
        }
        return this.mTouchableRegion;
    }

    public List<Rect> calculateTouchableRegionForDesktop() {
        ArrayList arrayList = new ArrayList();
        if (!this.mIsSceneGone) {
            arrayList.add(new Rect(0, this.mStatusBarHeight, this.mNotificationShadeWindowView.getWidth(), this.mNotificationShadeWindowView.getHeight()));
        }
        Region touchableRegion = this.mHeadsUpManager.getTouchableRegion();
        if (touchableRegion != null) {
            arrayList.add(touchableRegion.getBounds());
        }
        return arrayList;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ShadeTouchableRegionManager state:");
        printWriter.print("  mTouchableRegion=");
        printWriter.println(this.mTouchableRegion);
        printWriter.print("  mIsDesktopStatusBarEnabled=");
        printWriter.println(false);
        printWriter.print("  mShadeBounds=");
        printWriter.println((Object) null);
        printWriter.print("  mIsAnyShadeExpanded=");
        printWriter.println(this.mIsAnyShadeExpanded);
        printWriter.print("  mShouldAdjustInsets=");
        printWriter.println(this.mShouldAdjustInsets);
    }

    public final void initResources$1() {
        this.mDisplayCutoutTouchableRegionSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_13);
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    public void setup(@NonNull View view) {
        this.mNotificationShadeWindowView = view;
        this.mNotificationPanelView = view.findViewById(com.android.systemui.R.id.notification_panel);
    }

    public boolean shouldMakeEntireScreenTouchable() {
        return this.mIsAnyShadeExpanded || ((Boolean) this.mPrimaryBouncerInteractor.isShowing().getValue()).booleanValue() || this.mAlternateBouncerInteractor.isVisibleState() || this.mCommunalVisible.booleanValue() || this.mUnlockedScreenOffAnimationController.lightRevealAnimationPlaying;
    }

    public final void updateRegionForNotch(Region region) {
        WindowInsets rootWindowInsets = this.mNotificationShadeWindowView.getRootWindowInsets();
        if (rootWindowInsets == null) {
            Log.w("TouchableRegionManager", "StatusBarWindowView is not attached.");
            return;
        }
        DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
        if (displayCutout == null) {
            return;
        }
        Rect rect = new Rect();
        ScreenDecorations.DisplayCutoutView.boundsFromDirection(48, rect, displayCutout);
        rect.offset(0, this.mDisplayCutoutTouchableRegionSize);
        region.union(rect);
    }

    public final void updateTouchableRegion() {
        View view = this.mNotificationShadeWindowView;
        boolean z = (view == null || view.getRootWindowInsets() == null || this.mNotificationShadeWindowView.getRootWindowInsets().getDisplayCutout() == null) ? false : true;
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        boolean z2 = headsUpManager.hasPinnedHeadsUp() || headsUpManager.isHeadsUpAnimatingAwayValue() || this.mForceCollapsedUntilLayout || z || this.mNotificationShadeWindowController.getForcePluginOpen();
        if (z2 == this.mShouldAdjustInsets) {
            return;
        }
        ViewTreeObserver viewTreeObserver = this.mNotificationShadeWindowView.getViewTreeObserver();
        if (this.mNotificationShadeWindowView == null) {
            return;
        }
        ShadeTouchableRegionManager$$ExternalSyntheticLambda4 shadeTouchableRegionManager$$ExternalSyntheticLambda4 = this.mOnComputeInternalInsetsListener;
        if (z2) {
            viewTreeObserver.addOnComputeInternalInsetsListener(shadeTouchableRegionManager$$ExternalSyntheticLambda4);
            this.mNotificationShadeWindowView.requestLayout();
        } else {
            viewTreeObserver.removeOnComputeInternalInsetsListener(shadeTouchableRegionManager$$ExternalSyntheticLambda4);
        }
        this.mShouldAdjustInsets = z2;
    }
}
