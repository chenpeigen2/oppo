package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FontScalingTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    private static final String INTERACTION_JANK_TAG = "font_scaling";
    public static final String TILE_SPEC = "font_scaling";
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final Provider fontScalingDialogDelegateProvider;
    private QSTile.Icon icon;
    private final KeyguardStateController keyguardStateController;
    private final Handler mainHandler;
    private final QSSettingsPackageRepository settingsPackageRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.FontScalingTile$handleClick$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FontScalingTile$handleClick$runnable$1 $runnable;
        public /* synthetic */ FontScalingTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mActivityStarter.executeRunnableDismissingKeyguard(this.$runnable, null, true, true, false);
        }
    }

    public FontScalingTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, Provider provider, QSSettingsPackageRepository qSSettingsPackageRepository) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mainHandler = handler;
        this.keyguardStateController = keyguardStateController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.fontScalingDialogDelegateProvider = provider;
        this.settingsPackageRepository = qSSettingsPackageRepository;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.ic_qs_font_scaling);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return new Intent("android.settings.TEXT_READING_SETTINGS").setPackage(this.settingsPackageRepository.getSettingsPackageName());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_font_scaling_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        boolean z = (expandable == null || ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) ? false : true;
        FontScalingTile$handleClick$runnable$1 fontScalingTile$handleClick$runnable$1 = new FontScalingTile$handleClick$runnable$1();
        fontScalingTile$handleClick$runnable$1.this$0 = this;
        fontScalingTile$handleClick$runnable$1.$animateFromExpandable = z;
        fontScalingTile$handleClick$runnable$1.$expandable = expandable;
        VarHandle.storeStoreFence();
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = fontScalingTile$handleClick$runnable$1;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        if (this.icon == null) {
            this.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_font_scaling, this.mContext);
        }
        if (state != null) {
            state.label = this.mContext.getString(R.string.quick_settings_font_scaling_label);
        }
        if (state != null) {
            state.icon = this.icon;
        }
        if (state != null) {
            state.contentDescription = state.label;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        return new QSTile.State();
    }
}
