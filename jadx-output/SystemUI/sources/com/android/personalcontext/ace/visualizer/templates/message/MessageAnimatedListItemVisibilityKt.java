package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.Ref;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MessageAnimatedListItemVisibilityKt {
    public static final void AnimatedVisibilityAfterInitialComposition(Object obj, EnterTransition enterTransition, ExitTransition exitTransition, String str, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-965830575);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(obj) : composerStartRestartGroup.changedInstance(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(enterTransition) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(exitTransition) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-965830575, i2, -1, "com.android.personalcontext.ace.visualizer.templates.message.AnimatedVisibilityAfterInitialComposition (MessageAnimatedListItemVisibility.kt:114)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Ref();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Ref ref = (Ref) objRememberedValue;
            ref.setValue(obj == null ? ref.getValue() : obj);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new MutableTransitionState(Boolean.FALSE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue2;
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(mutableTransitionState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new MessageAnimatedListItemVisibilityKt$AnimatedVisibilityAfterInitialComposition$1$1(mutableTransitionState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue3, composerStartRestartGroup, 6);
            MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3 messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3 = new MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3();
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3.f$0 = ref;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3.f$1 = function3;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3.f$2 = i2;
            VarHandle.storeStoreFence();
            int i3 = i2 << 3;
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, (Modifier) null, enterTransition, exitTransition, str, ComposableLambdaKt.rememberComposableLambda(2049832233, true, messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 57344) | (i3 & 896) | 196608 | (i3 & 7168), 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4 messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4 = new MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4();
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4.f$0 = obj;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4.f$1 = enterTransition;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4.f$2 = exitTransition;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4.f$3 = str;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4.f$4 = function3;
            messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(messageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0166  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.runtime.Composer] */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void MessageAnimatedListItemVisibility(java.util.List<? extends T> r17, kotlin.jvm.functions.Function1 r18, kotlin.jvm.functions.Function1 r19, java.lang.String r20, kotlin.jvm.functions.Function3 r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.message.MessageAnimatedListItemVisibilityKt.MessageAnimatedListItemVisibility(java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }
}
