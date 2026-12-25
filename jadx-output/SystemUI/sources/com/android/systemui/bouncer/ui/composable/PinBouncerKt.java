package com.android.systemui.bouncer.ui.composable;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.animation.core.Easing;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.Easings;
import com.android.systemui.bouncer.ui.composable.PinAccessibilityEvent;
import com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PinBouncerKt {
    private static final String PinInputBullet;
    public static final float pinButtonErrorShrinkFactor;
    public static final float pinButtonMaxSize;
    public static final long pinButtonPressedDuration;
    private static final Easing pinButtonPressedEasing;
    public static final long pinButtonReleasedDuration;
    private static final Easing pinButtonReleasedEasing;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionButtonAppearance.values().length];
            try {
                ActionButtonAppearance actionButtonAppearance = ActionButtonAppearance.Hidden;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(84.0f);
        pinButtonMaxSize = fM4514constructorimpl;
        pinButtonErrorShrinkFactor = Dp.m4514constructorimpl(67.0f) / fM4514constructorimpl;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        pinButtonPressedDuration = DurationKt.toDuration(100, durationUnit);
        Easings easings = Easings.INSTANCE;
        pinButtonPressedEasing = easings.getLinear();
        pinButtonReleasedDuration = DurationKt.toDuration(420, durationUnit);
        pinButtonReleasedEasing = easings.getStandard();
        PinInputBullet = "•";
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* renamed from: ActionButton-6RhP_wg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5505ActionButton6RhP_wg(com.android.systemui.common.shared.model.Icon r24, boolean r25, kotlin.jvm.functions.Function0 r26, java.lang.String r27, kotlin.jvm.functions.Function0 r28, kotlin.jvm.functions.Function0 r29, java.lang.String r30, com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance r31, kotlin.jvm.functions.Function0 r32, long r33, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinBouncerKt.m5505ActionButton6RhP_wg(com.android.systemui.common.shared.model.Icon, boolean, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, com.android.systemui.bouncer.ui.viewmodel.ActionButtonAppearance, kotlin.jvm.functions.Function0, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015f  */
    /* renamed from: DigitButton-3EhgFcU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5506DigitButton3EhgFcU(int r27, boolean r28, kotlin.jvm.functions.Function1 r29, kotlin.jvm.functions.Function0 r30, kotlin.jvm.functions.Function0 r31, boolean r32, long r33, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinBouncerKt.m5506DigitButton3EhgFcU(int, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, long, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: PinPad-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5507PinPaduFdPcIQ(com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel r19, float r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinBouncerKt.m5507PinPaduFdPcIQ(com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    /* renamed from: PinPadButton-9lEHNbs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5508PinPadButton9lEHNbs(kotlin.jvm.functions.Function0 r37, boolean r38, long r39, long r41, boolean r43, androidx.compose.ui.Modifier r44, androidx.compose.foundation.interaction.MutableInteractionSource r45, kotlin.jvm.functions.Function0 r46, java.lang.String r47, kotlin.jvm.functions.Function0 r48, java.lang.String r49, kotlin.jvm.functions.Function3 r50, androidx.compose.runtime.Composer r51, int r52, int r53, int r54) {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinBouncerKt.m5508PinPadButton9lEHNbs(kotlin.jvm.functions.Function0, boolean, long, long, boolean, androidx.compose.ui.Modifier, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void RequestFocus(FocusRequester focusRequester, PinBouncerViewModel pinBouncerViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(27192545);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(focusRequester) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(pinBouncerViewModel) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(27192545, i2, -1, "com.android.systemui.bouncer.ui.composable.RequestFocus (PinBouncer.kt:589)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pinBouncerViewModel.isFocusRequested(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Boolean bool = (Boolean) stateCollectAsStateWithLifecycle.getValue();
            bool.booleanValue();
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | ((i2 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PinBouncerKt$RequestFocus$1$1(focusRequester, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(bool, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PinBouncerKt$$ExternalSyntheticLambda20 pinBouncerKt$$ExternalSyntheticLambda20 = new PinBouncerKt$$ExternalSyntheticLambda20();
            pinBouncerKt$$ExternalSyntheticLambda20.f$0 = focusRequester;
            pinBouncerKt$$ExternalSyntheticLambda20.f$1 = pinBouncerViewModel;
            pinBouncerKt$$ExternalSyntheticLambda20.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(pinBouncerKt$$ExternalSyntheticLambda20);
        }
    }

    public static final String getPinInputBullet() {
        return PinInputBullet;
    }

    public static final void sendAccessibilityEvent(View view, AccessibilityManager accessibilityManager, Function0 function0) {
        if (accessibilityManager.isEnabled()) {
            PinAccessibilityEvent pinAccessibilityEvent = (PinAccessibilityEvent) function0.invoke();
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(16);
            accessibilityEvent.setEnabled(true);
            accessibilityEvent.setPassword(true);
            String str = PinInputBullet;
            accessibilityEvent.setBeforeText(StringsKt__StringsJVMKt.repeat(str, pinAccessibilityEvent.getPinLengthBeforeChange()));
            if (pinAccessibilityEvent instanceof PinAccessibilityEvent.DigitAdded) {
                PinAccessibilityEvent.DigitAdded digitAdded = (PinAccessibilityEvent.DigitAdded) pinAccessibilityEvent;
                accessibilityEvent.getText().add(StringsKt__StringsJVMKt.repeat(str, digitAdded.getPinLengthBeforeChange()) + digitAdded.getDigitAdded());
                accessibilityEvent.setAddedCount(1);
                accessibilityEvent.setRemovedCount(0);
                accessibilityEvent.setFromIndex(digitAdded.getPinLengthBeforeChange());
            } else if (pinAccessibilityEvent instanceof PinAccessibilityEvent.CharacterDeleted) {
                PinAccessibilityEvent.CharacterDeleted characterDeleted = (PinAccessibilityEvent.CharacterDeleted) pinAccessibilityEvent;
                accessibilityEvent.getText().add(StringsKt__StringsJVMKt.repeat(str, characterDeleted.getPinLengthBeforeChange() - 1));
                accessibilityEvent.setAddedCount(0);
                accessibilityEvent.setRemovedCount(1);
                accessibilityEvent.setFromIndex(characterDeleted.getPinLengthBeforeChange() - 1);
            } else if (!(pinAccessibilityEvent instanceof PinAccessibilityEvent.TextCleared)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            } else {
                accessibilityEvent.setAddedCount(0);
                accessibilityEvent.setRemovedCount(((PinAccessibilityEvent.TextCleared) pinAccessibilityEvent).getPinLengthBeforeChange());
                accessibilityEvent.setFromIndex(0);
            }
            view.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }
}
