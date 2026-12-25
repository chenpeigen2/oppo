package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.volume.ui.navigation.VolumeNavigator$createNewVolumePanelDialog$2;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SystemUIDialogFactoryExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$create$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogDelegate {
        public /* synthetic */ Integer $dialogGravity;

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.dispatchTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
            return super.getHeight(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
            return super.getWidth(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final void onCreate(Dialog dialog, Bundle bundle) {
            SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
            super.onCreate(systemUIDialog, bundle);
            Integer num = this.$dialogGravity;
            if (num != null) {
                int iIntValue = num.intValue();
                Window window = systemUIDialog.getWindow();
                if (window != null) {
                    window.setGravity(iIntValue);
                }
            }
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
            super.onStart(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
            super.onStop(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.onTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DragHandle(android.app.Dialog r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            r0 = r20
            r1 = 590125960(0x232c9b88, float:9.357074E-18)
            r2 = r21
            androidx.compose.runtime.Composer r12 = r2.startRestartGroup(r1)
            boolean r2 = r12.changedInstance(r0)
            r3 = 2
            if (r2 == 0) goto L14
            r2 = 4
            goto L15
        L14:
            r2 = r3
        L15:
            r2 = r22 | r2
            r4 = r2 & 3
            r5 = 1
            r6 = 0
            if (r4 == r3) goto L1f
            r3 = r5
            goto L20
        L1f:
            r3 = r6
        L20:
            r4 = r2 & 1
            boolean r3 = r12.shouldExecute(r3, r4)
            if (r3 == 0) goto Ld4
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L34
            r3 = -1
            java.lang.String r4 = "com.android.systemui.statusbar.phone.DragHandle (SystemUIDialogFactoryExt.kt:375)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r2, r3, r4)
        L34:
            r1 = 2131956356(0x7f131284, float:1.9549265E38)
            java.lang.String r1 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r1, r12, r6)
            androidx.compose.ui.Modifier$Companion r13 = androidx.compose.ui.Modifier.Companion
            r2 = 1098907648(0x41800000, float:16.0)
            float r15 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r2)
            r2 = 1086324736(0x40c00000, float:6.0)
            float r17 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r2)
            r18 = 5
            r19 = 0
            r14 = 0
            r16 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m468paddingqDBjuR0$default(r13, r14, r15, r16, r17, r18, r19)
            boolean r3 = r12.changed(r1)
            java.lang.Object r4 = r12.rememberedValue()
            if (r3 != 0) goto L66
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L73
        L66:
            com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda3 r4 = new com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda3
            r4.<init>(r5)
            r4.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r4)
        L73:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.Modifier r13 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r2, r6, r4)
            boolean r1 = r12.changedInstance(r0)
            java.lang.Object r2 = r12.rememberedValue()
            if (r1 != 0) goto L8b
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L98
        L8b:
            com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda2 r2 = new com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda2
            r2.<init>(r5)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r2)
        L98:
            r17 = r2
            kotlin.jvm.functions.Function0 r17 = (kotlin.jvm.functions.Function0) r17
            r18 = 15
            r14 = 0
            r15 = 0
            r16 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ClickableKt.m161clickableoSLSa3U$default(r13, r14, r15, r16, r17, r18)
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r1.getColorScheme(r12, r6)
            long r4 = r3.m1173getOnSurfaceVariant0d7_KjU()
            androidx.compose.material3.Shapes r1 = r1.getShapes(r12, r6)
            androidx.compose.foundation.shape.CornerBasedShape r3 = r1.getExtraLarge()
            com.android.systemui.statusbar.phone.ComposableSingletons$SystemUIDialogFactoryExtKt r1 = com.android.systemui.statusbar.phone.ComposableSingletons$SystemUIDialogFactoryExtKt.INSTANCE
            kotlin.jvm.functions.Function2 r11 = r1.m6772x3cb98423()
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = 120(0x78, float:1.68E-43)
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            androidx.compose.material3.SurfaceKt.m1638SurfaceT9BRK9s(r2, r3, r4, r6, r8, r9, r10, r11, r12, r13, r14)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Ld7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ld7
        Ld4:
            r12.skipToGroupEnd()
        Ld7:
            androidx.compose.runtime.ScopeUpdateScope r1 = r12.endRestartGroup()
            if (r1 == 0) goto Lea
            com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda12 r2 = new com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda12
            r2.<init>()
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.updateScope(r2)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt.DragHandle(android.app.Dialog, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier bottomSheetClickable(androidx.compose.ui.Modifier r3, kotlin.jvm.functions.Function0 r4, androidx.compose.runtime.Composer r5, int r6) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.statusbar.phone.bottomSheetClickable (SystemUIDialogFactoryExt.kt:372)"
            r2 = -853331142(0xffffffffcd23333a, float:-1.7112771E8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r6, r0, r1)
        Lf:
            r0 = r6 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r1 = 32
            if (r0 <= r1) goto L1d
            boolean r0 = r5.changed(r4)
            if (r0 != 0) goto L21
        L1d:
            r6 = r6 & 48
            if (r6 != r1) goto L23
        L21:
            r6 = 1
            goto L24
        L23:
            r6 = 0
        L24:
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L3f
        L32:
            com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$bottomSheetClickable$1$1 r0 = new com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$bottomSheetClickable$1$1
            r0.<init>()
            r0.$onClick = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L3f:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r0 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r3, r4, r0)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L4e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt.bottomSheetClickable(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    public static final ComponentSystemUIDialog create(SystemUIDialogFactory systemUIDialogFactory, Context context, int i, boolean z, boolean z2, DialogDelegate dialogDelegate, boolean z3, Function3 function3) {
        ComponentSystemUIDialog componentSystemUIDialogCreate = systemUIDialogFactory.create(context, i, z, z2, dialogDelegate, z3);
        componentSystemUIDialogCreate.create();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(0);
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$0 = function3;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$1 = componentSystemUIDialogCreate;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-358964330, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0));
        componentSystemUIDialogCreate.setContentView(composeView);
        return componentSystemUIDialogCreate;
    }

    public static ComponentSystemUIDialog create$default(SystemUIDialogFactory systemUIDialogFactory, Context context, int i, boolean z, Integer num, DialogDelegate dialogDelegate, boolean z2, ComposableLambda composableLambda, int i2) {
        if ((i2 & 1) != 0) {
            context = systemUIDialogFactory.getApplicationContext();
        }
        Context context2 = context;
        if ((i2 & 2) != 0) {
            int i3 = SystemUIDialog.$r8$clinit;
            i = R.style.Theme_SystemUI_Dialog;
        }
        int i4 = i;
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            num = null;
        }
        Integer num2 = num;
        DialogDelegate dialogDelegate2 = dialogDelegate;
        if ((i2 & 32) != 0) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$dialogGravity = num2;
            VarHandle.storeStoreFence();
            dialogDelegate2 = anonymousClass1;
        }
        return create(systemUIDialogFactory, context2, i4, true, z3, num2, dialogDelegate2, (i2 & 64) != 0 ? false : z2, composableLambda);
    }

    /* renamed from: createBottomSheet-Hpu9SfQ, reason: not valid java name */
    public static final ComponentSystemUIDialog m6780createBottomSheetHpu9SfQ(SystemUIDialogFactory systemUIDialogFactory, Context context, int i, boolean z, Function3 function3, boolean z2, float f, Function2 function2) {
        EdgeToEdgeDialogDelegate edgeToEdgeDialogDelegate = new EdgeToEdgeDialogDelegate(new EdgeToEdgeDialogDelegate$$ExternalSyntheticLambda0());
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda1 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda1();
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$0 = z2;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$1 = f;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$2 = function2;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$3 = function3;
        VarHandle.storeStoreFence();
        return create(systemUIDialogFactory, context, i, z, false, edgeToEdgeDialogDelegate, false, ComposableLambdaKt.composableLambdaInstance(-1618371690, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1));
    }

    /* renamed from: createBottomSheet-Hpu9SfQ$default, reason: not valid java name */
    public static /* synthetic */ ComponentSystemUIDialog m6781createBottomSheetHpu9SfQ$default(SystemUIDialogFactory systemUIDialogFactory, Context context, ComposableLambda composableLambda, boolean z, float f, int i) {
        if ((i & 1) != 0) {
            context = systemUIDialogFactory.getApplicationContext();
        }
        Context context2 = context;
        if ((i & 16) != 0) {
            z = true;
        }
        return m6780createBottomSheetHpu9SfQ(systemUIDialogFactory, context2, R.style.Theme_SystemUI_BottomSheet, true, composableLambda, z, f, (i & 64) != 0 ? SystemUIDialogFactoryExtKt$createBottomSheet$1.INSTANCE : VolumeNavigator$createNewVolumePanelDialog$2.INSTANCE);
    }

    public static final ComponentSystemUIDialog create(SystemUIDialogFactory systemUIDialogFactory, Context context, int i, boolean z, boolean z2, Integer num, DialogDelegate dialogDelegate, boolean z3, Function3 function3) {
        return create(systemUIDialogFactory, context, i, z2, z, dialogDelegate, z3, function3);
    }
}
