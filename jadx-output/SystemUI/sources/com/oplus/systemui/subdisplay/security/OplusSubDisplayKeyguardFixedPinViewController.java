package com.oplus.systemui.subdisplay.security;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardFixedPinViewController extends OplusSubDisplayKeyguardPinBaseInputViewController {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final ReadWriteProperty entry$delegate;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final View.OnKeyListener onKeyListener;
    private final Lazy pinSimpleLockInputWidget$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardSecurityModel.SecurityMode.values().length];
            try {
                iArr[8] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(OplusSubDisplayKeyguardFixedPinViewController.class, StatisticsManager.UPLOAD_KEY_ENTRY, "getEntry()Ljava/lang/String;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Companion();
    }

    public OplusSubDisplayKeyguardFixedPinViewController(OplusSubDisplayKeyguardFixedPinView oplusSubDisplayKeyguardFixedPinView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, SubDisplayUiController subDisplayUiController, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusSubDisplayKeyguardFixedPinView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, subDisplayUiController, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        OplusSubDisplayKeyguardFixedPinViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardFixedPinViewController$$ExternalSyntheticLambda0 = new OplusSubDisplayKeyguardFixedPinViewController$$ExternalSyntheticLambda0();
        oplusSubDisplayKeyguardFixedPinViewController$$ExternalSyntheticLambda0.f$0 = oplusSubDisplayKeyguardFixedPinView;
        VarHandle.storeStoreFence();
        this.pinSimpleLockInputWidget$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardFixedPinViewController$$ExternalSyntheticLambda0);
        OplusSubDisplayKeyguardFixedPinViewController$onKeyListener$1 oplusSubDisplayKeyguardFixedPinViewController$onKeyListener$1 = new OplusSubDisplayKeyguardFixedPinViewController$onKeyListener$1();
        oplusSubDisplayKeyguardFixedPinViewController$onKeyListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onKeyListener = oplusSubDisplayKeyguardFixedPinViewController$onKeyListener$1;
        this.entry$delegate = new ObservableProperty() { // from class: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardFixedPinViewController$special$$inlined$observable$1
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty kProperty, Object obj, Object obj2) throws Resources.NotFoundException {
                SubPinSimpleLockInputWidget pinSimpleLockInputWidget;
                String str = (String) obj2;
                String str2 = (String) obj;
                OplusSubDisplayKeyguardFixedPinViewController oplusSubDisplayKeyguardFixedPinViewController = this.this$0;
                int maxEntryLength = oplusSubDisplayKeyguardFixedPinViewController.getMaxEntryLength();
                int length = str.length();
                if (length < 0 || length > maxEntryLength) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.length() == 1) {
                    oplusSubDisplayKeyguardFixedPinViewController.displayDefaultSecurityMessage(false);
                }
                int length2 = str.length() - str2.length();
                if (length2 != -1) {
                    if (length2 == 1 && (pinSimpleLockInputWidget = oplusSubDisplayKeyguardFixedPinViewController.getPinSimpleLockInputWidget()) != null) {
                        pinSimpleLockInputWidget.setOneCode(str.length());
                        return;
                    }
                    return;
                }
                SubPinSimpleLockInputWidget pinSimpleLockInputWidget2 = oplusSubDisplayKeyguardFixedPinViewController.getPinSimpleLockInputWidget();
                if (pinSimpleLockInputWidget2 != null) {
                    pinSimpleLockInputWidget2.setDeleteLast(true);
                }
            }
        };
    }

    private final String getEntry() {
        return (String) this.entry$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMaxEntryLength() {
        KeyguardSecurityModel.SecurityMode securityMode = getSecurityMode();
        return (securityMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[securityMode.ordinal()]) == 1 ? 6 : 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SubPinSimpleLockInputWidget getPinSimpleLockInputWidget() {
        return (SubPinSimpleLockInputWidget) this.pinSimpleLockInputWidget$delegate.getValue();
    }

    private final void setEntry(String str) {
        this.entry$delegate.setValue(this, $$delegatedProperties[0], str);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public LockscreenCredential getEnteredCredential() {
        getChecker().setEntry(getEntry());
        return LockscreenCredential.createPinOrNone(getEntry());
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public String inputEntry() {
        return getEntry();
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public final void onDeleteClick() {
        String entry = getEntry();
        int maxEntryLength = getMaxEntryLength();
        int length = entry.length();
        if (1 > length || length >= maxEntryLength) {
            return;
        }
        setEntry(LayoutNode$$ExternalSyntheticOutline0.m(1, 0, entry));
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public final void onNumberClick(int i) {
        super.onNumberClick(i);
        getKeyguardSecurityCallback().userActivity();
        getKeyguardSecurityCallback().onUserInput();
        SubPinSimpleLockInputWidget pinSimpleLockInputWidget = getPinSimpleLockInputWidget();
        if (pinSimpleLockInputWidget != null) {
            pinSimpleLockInputWidget.setVisibility(0);
        }
        setEntry(getEntry() + i);
        OplusLockIconView$$ExternalSyntheticOutline0.m(getEntry().length(), "entry.length", OplusSubDisplayKeyguardPinBaseInputViewController.TAG);
        if (getEntry().length() == getMaxEntryLength()) {
            verifyPasswordAndUnlock();
            setEntry("");
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        SubPinSimpleLockInputWidget pinSimpleLockInputWidget = getPinSimpleLockInputWidget();
        if (pinSimpleLockInputWidget != null) {
            pinSimpleLockInputWidget.setOnKeyListener(this.onKeyListener);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController
    public final void resetState$1() {
        super.resetState$1();
        setEntry("");
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public final void updateInputWidget(boolean z) {
        if (z) {
            SubPinSimpleLockInputWidget pinSimpleLockInputWidget = getPinSimpleLockInputWidget();
            if (pinSimpleLockInputWidget != null) {
                pinSimpleLockInputWidget.setVisibility(4);
                return;
            }
            return;
        }
        SubPinSimpleLockInputWidget pinSimpleLockInputWidget2 = getPinSimpleLockInputWidget();
        if (pinSimpleLockInputWidget2 != null) {
            pinSimpleLockInputWidget2.setVisibility(0);
        }
    }
}
