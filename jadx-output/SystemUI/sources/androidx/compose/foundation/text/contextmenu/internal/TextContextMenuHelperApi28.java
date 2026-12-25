package androidx.compose.foundation.text.contextmenu.internal;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextContextMenuHelperApi28 {
    public static final TextContextMenuHelperApi28 INSTANCE = new TextContextMenuHelperApi28();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$textClassificationItem$5, reason: invalid class name */
    public final class AnonymousClass5 implements Function3 {
        public /* synthetic */ Object $action;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            switch (this.$r8$classId) {
                case 0:
                    long j = ((Color) obj).value;
                    Composer composer = (Composer) obj2;
                    int iIntValue = ((Number) obj3).intValue();
                    if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1261173016, iIntValue, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)");
                        }
                        TextContextMenuHelperApi28.INSTANCE.IconBox(((RemoteAction) this.$action).getIcon(), composer, 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer.skipToGroupEnd();
                    }
                    break;
                default:
                    long j2 = ((Color) obj).value;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue2 = ((Number) obj3).intValue();
                    if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1123224187, iIntValue2, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:247)");
                        }
                        TextContextMenuHelperApi28.INSTANCE.IconBox((Drawable) this.$action, composer2, 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer2.skipToGroupEnd();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    public final void IconBox(Icon icon, Composer composer, int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        TextContextMenuHelperApi28$$ExternalSyntheticLambda4 textContextMenuHelperApi28$$ExternalSyntheticLambda4;
        Composer composerStartRestartGroup = composer.startRestartGroup(2116504409);
        int i2 = i | (composerStartRestartGroup.changedInstance(icon) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2116504409, i2, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed(icon) | composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = icon.loadDrawable(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Drawable drawable = (Drawable) objRememberedValue;
            if (drawable == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    textContextMenuHelperApi28$$ExternalSyntheticLambda4 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda4(0);
                    textContextMenuHelperApi28$$ExternalSyntheticLambda4.f$0 = this;
                    textContextMenuHelperApi28$$ExternalSyntheticLambda4.f$1 = icon;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(textContextMenuHelperApi28$$ExternalSyntheticLambda4);
                }
                return;
            }
            IconBox(drawable, composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            textContextMenuHelperApi28$$ExternalSyntheticLambda4 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda4(1);
            textContextMenuHelperApi28$$ExternalSyntheticLambda4.f$0 = this;
            textContextMenuHelperApi28$$ExternalSyntheticLambda4.f$1 = icon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textContextMenuHelperApi28$$ExternalSyntheticLambda4);
        }
    }

    public final void textClassificationItem(ContextMenuScope contextMenuScope, Context context, TextContextMenuTextClassificationItem textContextMenuTextClassificationItem) {
        if (context == null) {
            return;
        }
        int index = textContextMenuTextClassificationItem.getIndex();
        TextClassification textClassification = textContextMenuTextClassificationItem.getTextClassification();
        int i = 0;
        ComposableLambda composableLambdaComposableLambdaInstance = null;
        int i2 = 1;
        if (index < 0) {
            TextContextMenuHelperApi28$$ExternalSyntheticLambda0 textContextMenuHelperApi28$$ExternalSyntheticLambda0 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda0(0);
            textContextMenuHelperApi28$$ExternalSyntheticLambda0.f$0 = textClassification;
            VarHandle.storeStoreFence();
            Drawable icon = textClassification.getIcon();
            if (icon != null) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(i2);
                anonymousClass5.$action = icon;
                VarHandle.storeStoreFence();
                composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1123224187, true, anonymousClass5);
            }
            TextContextMenuHelperApi28$$ExternalSyntheticLambda1 textContextMenuHelperApi28$$ExternalSyntheticLambda1 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda1();
            textContextMenuHelperApi28$$ExternalSyntheticLambda1.f$0 = context;
            textContextMenuHelperApi28$$ExternalSyntheticLambda1.f$1 = textClassification;
            VarHandle.storeStoreFence();
            ContextMenuScope.item$default(contextMenuScope, textContextMenuHelperApi28$$ExternalSyntheticLambda0, composableLambdaComposableLambdaInstance, textContextMenuHelperApi28$$ExternalSyntheticLambda1, 6);
            return;
        }
        RemoteAction remoteAction = textClassification.getActions().get(index);
        boolean z = index == 0;
        TextContextMenuHelperApi28$$ExternalSyntheticLambda0 textContextMenuHelperApi28$$ExternalSyntheticLambda02 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda0(1);
        textContextMenuHelperApi28$$ExternalSyntheticLambda02.f$0 = remoteAction;
        VarHandle.storeStoreFence();
        if (z || remoteAction.shouldShowIcon()) {
            AnonymousClass5 anonymousClass52 = new AnonymousClass5(i);
            anonymousClass52.$action = remoteAction;
            VarHandle.storeStoreFence();
            composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1261173016, true, anonymousClass52);
        }
        TextContextMenuHelperApi28$$ExternalSyntheticLambda3 textContextMenuHelperApi28$$ExternalSyntheticLambda3 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda3();
        textContextMenuHelperApi28$$ExternalSyntheticLambda3.f$0 = remoteAction;
        VarHandle.storeStoreFence();
        ContextMenuScope.item$default(contextMenuScope, textContextMenuHelperApi28$$ExternalSyntheticLambda02, composableLambdaComposableLambdaInstance, textContextMenuHelperApi28$$ExternalSyntheticLambda3, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IconBox(android.graphics.drawable.Drawable r6, androidx.compose.runtime.Composer r7, int r8) {
        /*
            r5 = this;
            r0 = 257732500(0xf5caf94, float:1.08806526E-29)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            boolean r1 = r7.changedInstance(r6)
            r2 = 2
            if (r1 == 0) goto L10
            r1 = 4
            goto L11
        L10:
            r1 = r2
        L11:
            r8 = r8 | r1
            r1 = r8 & 3
            r3 = 0
            if (r1 == r2) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = r3
        L1a:
            r4 = r8 & 1
            boolean r1 = r7.shouldExecute(r1, r4)
            if (r1 == 0) goto L6c
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2e
            r1 = -1
            java.lang.String r4 = "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r4)
        L2e:
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.contextmenu.ContextMenuSpec r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r0 = r0.m220getIconSizeD9Ej5fM()
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.SizeKt.m504size3ABfNKs(r8, r0)
            boolean r0 = r7.changedInstance(r6)
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L4c
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L59
        L4c:
            androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda6 r1 = new androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda6
            r1.<init>()
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r1)
        L59:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r8, r1)
            androidx.compose.foundation.layout.BoxKt.Box(r8, r7, r3)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L6f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L6f
        L6c:
            r7.skipToGroupEnd()
        L6f:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L84
            androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda4 r8 = new androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda4
            r8.<init>(r2)
            r8.f$0 = r5
            r8.f$1 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateScope(r8)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox(android.graphics.drawable.Drawable, androidx.compose.runtime.Composer, int):void");
    }
}
