package com.android.systemui.accessibility.shortcutchooser.ui.startable;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel;
import com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutChooserDialogStartable implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final SystemUIDialogFactory dialogFactory;
    private ComponentSystemUIDialog dialogInstance;
    private final ShortcutChooserDialogViewModel viewModel;
    private final ShortcutChooserDialogViewModel.Factory viewModelFactory;
    private ComponentSystemUIDialog warningDialogInstance;

    public static Unit $r8$lambda$58tyAZS1V3DYku1CrgvpCBoKaqM(ShortcutChooserDialogStartable shortcutChooserDialogStartable, int i, AccessibilityTargetModel accessibilityTargetModel) {
        shortcutChooserDialogStartable.viewModel.enableShortcutForTarget(!accessibilityTargetModel.isAssigned, i, accessibilityTargetModel.getTargetName());
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$5mOLqG2ZWKe3eQDlUJb5J0c8_7I(ShortcutChooserDialogStartable shortcutChooserDialogStartable, int i, int i2, AccessibilityTargetModel accessibilityTargetModel) {
        shortcutChooserDialogStartable.viewModel.performAccessibilityShortcut(i, i2, accessibilityTargetModel.getTargetName());
        shortcutChooserDialogStartable.viewModel.dismissDialog();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$6MrsJO403R-oGB0hkwqck9g-glM, reason: not valid java name */
    public static Unit m5454$r8$lambda$6MrsJO403RoGB0hkwqck9gglM(ShortcutChooserDialogStartable shortcutChooserDialogStartable) {
        shortcutChooserDialogStartable.viewModel.dismissDialog();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$7HH2CCLQ4iC6_M1GZ1sAwBjPIAQ(ShortcutChooserDialogStartable shortcutChooserDialogStartable, AccessibilityTargetModel accessibilityTargetModel) {
        shortcutChooserDialogStartable.viewModel.allowUntrustedService(accessibilityTargetModel);
        shortcutChooserDialogStartable.viewModel.dismissWarningDialog();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$Cuf2AH5_WJVRP3d6T_bdCkdqYTg(ShortcutChooserDialogStartable shortcutChooserDialogStartable, int i, int i2, AccessibilityTargetModel accessibilityTargetModel) {
        if (!shortcutChooserDialogStartable.viewModel.showWarningDialogIfNeeded(accessibilityTargetModel)) {
            shortcutChooserDialogStartable.viewModel.performAccessibilityShortcut(i, i2, accessibilityTargetModel.getTargetName());
            shortcutChooserDialogStartable.viewModel.dismissDialog();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$V2Hvpq_7zeNCUEkfTxuu_Eo91jg(ShortcutChooserDialogStartable shortcutChooserDialogStartable, AccessibilityTargetModel accessibilityTargetModel) {
        shortcutChooserDialogStartable.viewModel.denyUntrustedService(accessibilityTargetModel);
        shortcutChooserDialogStartable.viewModel.dismissWarningDialog();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$YR4aPleXEOJhWODHmC_nMFsY7-U, reason: not valid java name */
    public static Unit m5455$r8$lambda$YR4aPleXEOJhWODHmC_nMFsY7U(ShortcutChooserDialogStartable shortcutChooserDialogStartable) {
        shortcutChooserDialogStartable.viewModel.dismissDialog();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$mYcMxo95QO2H5qV8tLMyGb-R_ro, reason: not valid java name */
    public static Unit m5456$r8$lambda$mYcMxo95QO2H5qV8tLMyGbR_ro(ShortcutChooserDialogStartable shortcutChooserDialogStartable, AccessibilityTargetModel accessibilityTargetModel) {
        CoroutineTracingKt.launchTraced$default(shortcutChooserDialogStartable.applicationScope, null, null, null, new ShortcutChooserDialogStartable$createDialog$1$11$1$1$1(shortcutChooserDialogStartable, accessibilityTargetModel, null), 7);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$qMl5XdID6bbmstRFL8eqV5y0NB4(ShortcutChooserDialogStartable shortcutChooserDialogStartable, int i) {
        CoroutineTracingKt.launchTraced$default(shortcutChooserDialogStartable.applicationScope, null, null, null, new ShortcutChooserDialogStartable$createDialog$1$3$1$1$1(shortcutChooserDialogStartable, i, null), 7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$r5e8TVJDXkTGU2ucojc9XN5Y2Cg(com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable r20, com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel r21, int r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable.$r8$lambda$r5e8TVJDXkTGU2ucojc9XN5Y2Cg(com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable, com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel, int, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public ShortcutChooserDialogStartable(ShortcutChooserDialogViewModel.Factory factory, SystemUIDialogFactory systemUIDialogFactory, CoroutineScope coroutineScope) {
        this.viewModelFactory = factory;
        this.dialogFactory = systemUIDialogFactory;
        this.applicationScope = coroutineScope;
        this.viewModel = factory.create();
    }

    public static final void access$createDialog(ShortcutChooserDialogStartable shortcutChooserDialogStartable) {
        DialogRequestModel dialogRequestModel = (DialogRequestModel) shortcutChooserDialogStartable.viewModel.getDialogRequest().getValue();
        Context dialogContextByDisplayId = shortcutChooserDialogStartable.viewModel.getDialogContextByDisplayId(dialogRequestModel.getDisplayId());
        int displayId = dialogContextByDisplayId.getDisplayId();
        SystemUIDialogFactory systemUIDialogFactory = shortcutChooserDialogStartable.dialogFactory;
        ShortcutChooserDialogStartable$$ExternalSyntheticLambda0 shortcutChooserDialogStartable$$ExternalSyntheticLambda0 = new ShortcutChooserDialogStartable$$ExternalSyntheticLambda0();
        shortcutChooserDialogStartable$$ExternalSyntheticLambda0.f$0 = shortcutChooserDialogStartable;
        shortcutChooserDialogStartable$$ExternalSyntheticLambda0.f$1 = dialogRequestModel;
        shortcutChooserDialogStartable$$ExternalSyntheticLambda0.f$2 = displayId;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, dialogContextByDisplayId, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(-650038632, true, shortcutChooserDialogStartable$$ExternalSyntheticLambda0), 126);
        ShortcutChooserDialogStartable$createDialog$2$1 shortcutChooserDialogStartable$createDialog$2$1 = new ShortcutChooserDialogStartable$createDialog$2$1(0);
        shortcutChooserDialogStartable$createDialog$2$1.this$0 = shortcutChooserDialogStartable;
        VarHandle.storeStoreFence();
        componentSystemUIDialogCreate$default.setOnDismissListener(shortcutChooserDialogStartable$createDialog$2$1);
        componentSystemUIDialogCreate$default.show();
        shortcutChooserDialogStartable.dialogInstance = componentSystemUIDialogCreate$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$observeDialogState(com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$1 r0 = (com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$1 r0 = new com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel r7 = r6.viewModel
            kotlinx.coroutines.flow.StateFlow r7 = r7.getDialogType()
            com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$2 r2 = new com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$2
            r5 = 0
            r2.<init>(r5)
            r2.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r6 = r7.collect(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable.access$observeDialogState(com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$observeWarningDialogState(com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeWarningDialogState$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeWarningDialogState$1 r0 = (com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeWarningDialogState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeWarningDialogState$1 r0 = new com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeWarningDialogState$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel r6 = r5.viewModel
            kotlinx.coroutines.flow.StateFlow r6 = r6.getWarningDialogTarget()
            com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$2 r2 = new com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable$observeDialogState$2
            r2.<init>(r4)
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable.access$observeWarningDialogState(com.android.systemui.accessibility.shortcutchooser.ui.startable.ShortcutChooserDialogStartable, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$showWarningDialog(ShortcutChooserDialogStartable shortcutChooserDialogStartable, AccessibilityTargetModel accessibilityTargetModel) {
        AccessibilityServiceInfo accessibilityServiceInfo = shortcutChooserDialogStartable.viewModel.getAccessibilityServiceInfo(accessibilityTargetModel);
        if (accessibilityServiceInfo != null) {
            SystemUIDialogFactory systemUIDialogFactory = shortcutChooserDialogStartable.dialogFactory;
            ShortcutChooserDialogStartable$$ExternalSyntheticLambda1 shortcutChooserDialogStartable$$ExternalSyntheticLambda1 = new ShortcutChooserDialogStartable$$ExternalSyntheticLambda1();
            shortcutChooserDialogStartable$$ExternalSyntheticLambda1.f$0 = accessibilityServiceInfo;
            shortcutChooserDialogStartable$$ExternalSyntheticLambda1.f$1 = shortcutChooserDialogStartable;
            shortcutChooserDialogStartable$$ExternalSyntheticLambda1.f$2 = accessibilityTargetModel;
            VarHandle.storeStoreFence();
            ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(233048823, true, shortcutChooserDialogStartable$$ExternalSyntheticLambda1), 127);
            ShortcutChooserDialogStartable$createDialog$2$1 shortcutChooserDialogStartable$createDialog$2$1 = new ShortcutChooserDialogStartable$createDialog$2$1(1);
            shortcutChooserDialogStartable$createDialog$2$1.this$0 = shortcutChooserDialogStartable;
            VarHandle.storeStoreFence();
            componentSystemUIDialogCreate$default.setOnDismissListener(shortcutChooserDialogStartable$createDialog$2$1);
            componentSystemUIDialogCreate$default.show();
            shortcutChooserDialogStartable.warningDialogInstance = componentSystemUIDialogCreate$default;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineScope coroutineScope = this.applicationScope;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new ShortcutChooserDialogStartable$start$1$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new ShortcutChooserDialogStartable$start$1$2(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new ShortcutChooserDialogStartable$start$1$3(this, null), 7);
    }
}
