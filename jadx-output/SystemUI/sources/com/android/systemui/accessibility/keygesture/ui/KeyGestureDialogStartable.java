package com.android.systemui.accessibility.keygesture.ui;

import android.content.ComponentName;
import android.content.Context;
import android.text.Annotation;
import android.text.Spanned;
import android.view.Display;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.foundation.text.InlineTextContentKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.accessibility.util.AccessibilityUtils;
import com.android.internal.accessibility.util.TtsPrompt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor;
import com.android.systemui.accessibility.keygesture.shared.model.DialogContentSection;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyGestureDialogStartable implements CoreStartable {
    public static final String ICON_INLINE_CONTENT_ID = "iconInlineContentId";
    public static final String TAG = "KeyGestureDialogStartable";
    private final Context context;
    private ComponentSystemUIDialog currentDialog;
    private final SystemUIDialogFactory dialogFactory;
    public int dialogType;
    private final DisplayRepository displayRepository;
    private final KeyGestureDialogInteractor interactor;
    private final CoroutineScope mainScope;
    public static final Companion Companion = new Companion();
    private static final CornerSize FOCUS_RING_CORNER_SIZE = CornerSizeKt.m634CornerSize0680j_4(Dp.m4514constructorimpl(28.0f));
    public static final float FOCUS_RING_STROKE_WIDTH = Dp.m4514constructorimpl(2.0f);
    public static final float FOCUS_RING_PADDING_HORIZONTAL = Dp.m4514constructorimpl(3.0f);
    public static final float FOCUS_RING_PADDING_VERTICAL = Dp.m4514constructorimpl(-3.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class BaseDialogDelegate implements DialogBehaviorDelegate {
        private final KeyGestureDialogInteractor interactor;

        public BaseDialogDelegate(KeyGestureDialogInteractor keyGestureDialogInteractor) {
            this.interactor = keyGestureDialogInteractor;
        }

        public final KeyGestureDialogInteractor getInteractor() {
            return this.interactor;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public int getNegativeButtonTextId() {
            return R.string.accessibility_key_gesture_shortcut_not_yet_enabled_negative_button_text;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public int getPositiveButtonTextId() {
            return R.string.accessibility_key_gesture_shortcut_not_yet_enabled_positive_button_text;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogCanceled(keyGestureConfirmInfo);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogCreated(keyGestureConfirmInfo);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogDismissed(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogDismissed(keyGestureConfirmInfo);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onPositiveButtonClick(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            this.interactor.enableShortcutsForTargets(true, keyGestureConfirmInfo.getTargetName());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class DefaultDialogDelegate extends BaseDialogDelegate {
        public DefaultDialogDelegate(KeyGestureDialogInteractor keyGestureDialogInteractor) {
            super(keyGestureDialogInteractor);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogCanceled(keyGestureConfirmInfo);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogCreated(keyGestureConfirmInfo);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogDismissed(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogDismissed(keyGestureConfirmInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface DialogBehaviorDelegate {
        int getNegativeButtonTextId();

        int getPositiveButtonTextId();

        default void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }

        default void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }

        default void onDialogDismissed(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }

        void onPositiveButtonClick(KeyGestureConfirmInfo keyGestureConfirmInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MagnifyMagnificationDialogDelegate extends BaseDialogDelegate {
        public final int negativeButtonTextId;
        public final int positiveButtonTextId;

        public MagnifyMagnificationDialogDelegate(KeyGestureDialogInteractor keyGestureDialogInteractor) {
            super(keyGestureDialogInteractor);
            this.negativeButtonTextId = R.string.accessibility_key_gesture_magnification_dialog_negative_button_text;
            this.positiveButtonTextId = R.string.accessibility_key_gesture_magnification_dialog_positive_button_text;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public int getNegativeButtonTextId() {
            return this.negativeButtonTextId;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public int getPositiveButtonTextId() {
            return this.positiveButtonTextId;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            getInteractor().enableShortcutsForTargets(false, keyGestureConfirmInfo.getTargetName());
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            getInteractor().enableShortcutsForTargets(true, keyGestureConfirmInfo.getTargetName());
            getInteractor().enableMagnificationAndZoomIn(keyGestureConfirmInfo.getDisplayId());
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public /* bridge */ /* synthetic */ void onDialogDismissed(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            super.onDialogDismissed(keyGestureConfirmInfo);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onPositiveButtonClick(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ScreenReaderDialogDelegate extends BaseDialogDelegate {
        private final Context context;
        private TtsPrompt ttsPrompt;

        public ScreenReaderDialogDelegate(Context context, KeyGestureDialogInteractor keyGestureDialogInteractor) {
            super(keyGestureDialogInteractor);
            this.context = context;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            getInteractor().enableShortcutsForTargets(false, keyGestureConfirmInfo.getTargetName());
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            String strFlattenToString;
            CharSequence ttsText;
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(keyGestureConfirmInfo.getTargetName());
            if (componentNameUnflattenFromString != null && (strFlattenToString = componentNameUnflattenFromString.flattenToString()) != null) {
                if (AccessibilityUtils.isAccessibilityServiceEnabled(this.context, strFlattenToString)) {
                    strFlattenToString = null;
                }
                if (strFlattenToString != null && (ttsText = keyGestureConfirmInfo.getTtsText()) != null) {
                    this.ttsPrompt = getInteractor().createTtsPromptForText(ttsText);
                }
            }
            getInteractor().enableShortcutsForTargets(true, keyGestureConfirmInfo.getTargetName());
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onDialogDismissed(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            TtsPrompt ttsPrompt = this.ttsPrompt;
            if (ttsPrompt != null) {
                ttsPrompt.dismiss();
            }
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.DialogBehaviorDelegate
        public void onPositiveButtonClick(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C00721 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ KeyGestureDialogStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00721(KeyGestureDialogStartable keyGestureDialogStartable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyGestureDialogStartable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00721 c00721 = new C00721(this.this$0, continuation);
                c00721.L$0 = obj;
                return c00721;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00721) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                KeyGestureDialogStartable.access$processDialogRequest(this.this$0, pair);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyGestureDialogStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow keyGestureConfirmDialogRequest = KeyGestureDialogStartable.this.interactor.getKeyGestureConfirmDialogRequest();
                C00721 c00721 = new C00721(KeyGestureDialogStartable.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(keyGestureConfirmDialogRequest, c00721, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$5ahzKMY46AONwMsRTFA3pZW6XvU(boolean r16, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate r17, com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo r18, com.android.systemui.statusbar.phone.SystemUIDialog r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            r7 = r20
            r3 = r21
            r4 = r3 & 3
            r5 = 2
            r6 = 0
            r8 = 1
            if (r4 == r5) goto L13
            r4 = r8
            goto L14
        L13:
            r4 = r6
        L14:
            r5 = r3 & 1
            boolean r4 = r7.shouldExecute(r4, r5)
            if (r4 == 0) goto Lb3
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2b
            r4 = -1
            java.lang.String r5 = "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous>.<anonymous>.<anonymous> (KeyGestureDialogStartable.kt:321)"
            r9 = 258963698(0xf6f78f2, float:1.1806903E-29)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r3, r4, r5)
        L2b:
            if (r16 == 0) goto L4f
            r3 = 1026435492(0x3d2e29a4, float:0.04252018)
            r7.startReplaceGroup(r3)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r3.getColorScheme(r7, r6)
            long r10 = r3.m1180getPrimary0d7_KjU()
            androidx.compose.foundation.shape.CornerSize r12 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_CORNER_SIZE
            float r14 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_PADDING_HORIZONTAL
            float r15 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_PADDING_VERTICAL
            float r13 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_STROKE_WIDTH
            androidx.compose.ui.Modifier r3 = com.android.systemui.qs.ui.compose.BorderOnFocusKt.m6557borderOnFocusTIErZ5U(r9, r10, r12, r13, r14, r15)
            r7.endReplaceGroup()
            goto L5a
        L4f:
            r3 = 1027193752(0x3d39bb98, float:0.04534492)
            r7.startReplaceGroup(r3)
            r7.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
        L5a:
            boolean r4 = r7.changedInstance(r0)
            boolean r5 = r7.changedInstance(r1)
            r4 = r4 | r5
            boolean r5 = r7.changedInstance(r2)
            r4 = r4 | r5
            java.lang.Object r5 = r7.rememberedValue()
            if (r4 != 0) goto L76
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L87
        L76:
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda12 r5 = new com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda12
            r5.<init>()
            r5.f$0 = r0
            r5.f$1 = r1
            r5.f$2 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r5)
        L87:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda7 r1 = new com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda7
            r1.<init>(r8)
            r1.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 54
            r2 = -1930233806(0xffffffff8cf2f832, float:-3.743538E-31)
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r8, r1, r7, r0)
            r8 = 1572864(0x180000, float:2.204052E-39)
            r9 = 60
            r2 = 0
            r1 = r3
            r3 = 0
            r4 = 0
            r0 = r5
            r5 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb6
        Lb3:
            r20.skipToGroupEnd()
        Lb6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.$r8$lambda$5ahzKMY46AONwMsRTFA3pZW6XvU(boolean, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$BaseDialogDelegate, com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo, com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$5fPshrP_AC2wpooqPAjwPgL7qBw(boolean r14, com.android.systemui.statusbar.phone.SystemUIDialog r15, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate r16, androidx.compose.runtime.Composer r17, int r18) {
        /*
            r6 = r17
            r0 = r18
            r1 = r0 & 3
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == r2) goto Ld
            r1 = r4
            goto Le
        Ld:
            r1 = r3
        Le:
            r2 = r0 & 1
            boolean r1 = r6.shouldExecute(r1, r2)
            if (r1 == 0) goto La0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L25
            r1 = -1
            java.lang.String r2 = "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous>.<anonymous>.<anonymous> (KeyGestureDialogStartable.kt:295)"
            r5 = 1830198481(0x6d169cd1, float:2.9132707E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r0, r1, r2)
        L25:
            if (r14 == 0) goto L4a
            r14 = -1166693370(0xffffffffba75ac06, float:-9.371642E-4)
            r6.startReplaceGroup(r14)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.material3.MaterialTheme r14 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r14 = r14.getColorScheme(r6, r3)
            long r8 = r14.m1180getPrimary0d7_KjU()
            androidx.compose.foundation.shape.CornerSize r10 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_CORNER_SIZE
            float r12 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_PADDING_HORIZONTAL
            float r13 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_PADDING_VERTICAL
            float r11 = com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FOCUS_RING_STROKE_WIDTH
            androidx.compose.ui.Modifier r14 = com.android.systemui.qs.ui.compose.BorderOnFocusKt.m6557borderOnFocusTIErZ5U(r7, r8, r10, r11, r12, r13)
            r6.endReplaceGroup()
        L48:
            r1 = r14
            goto L56
        L4a:
            r14 = -1165874567(0xffffffffba822a79, float:-9.930871E-4)
            r6.startReplaceGroup(r14)
            r6.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r14 = androidx.compose.ui.Modifier.Companion
            goto L48
        L56:
            boolean r14 = r6.changedInstance(r15)
            java.lang.Object r0 = r6.rememberedValue()
            if (r14 != 0) goto L68
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r0 != r14) goto L75
        L68:
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda6 r0 = new com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda6
            r0.<init>()
            r0.f$0 = r15
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        L75:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda7 r14 = new com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda7
            r14.<init>(r3)
            r15 = r16
            r14.f$0 = r15
            java.lang.invoke.VarHandle.storeStoreFence()
            r15 = 54
            r2 = 2029195760(0x78f311f0, float:3.9440374E34)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r4, r14, r6, r15)
            r7 = 196608(0x30000, float:2.75506E-40)
            r8 = 28
            r2 = 0
            r3 = 0
            r4 = 0
            com.android.compose.PlatformButtonsKt.PlatformOutlinedButton(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La3
        La0:
            r17.skipToGroupEnd()
        La3:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.$r8$lambda$5fPshrP_AC2wpooqPAjwPgL7qBw(boolean, com.android.systemui.statusbar.phone.SystemUIDialog, com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$BaseDialogDelegate, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public KeyGestureDialogStartable(Context context, DisplayRepository displayRepository, KeyGestureDialogInteractor keyGestureDialogInteractor, SystemUIDialogFactory systemUIDialogFactory, CoroutineScope coroutineScope) {
        this.context = context;
        this.displayRepository = displayRepository;
        this.interactor = keyGestureDialogInteractor;
        this.dialogFactory = systemUIDialogFactory;
        this.mainScope = coroutineScope;
    }

    public static final void access$processDialogRequest(KeyGestureDialogStartable keyGestureDialogStartable, Pair pair) {
        ComponentSystemUIDialog componentSystemUIDialog;
        keyGestureDialogStartable.getClass();
        if (((Boolean) pair.getFirst()).booleanValue()) {
            keyGestureDialogStartable.createDialog((KeyGestureConfirmInfo) pair.getSecond());
            return;
        }
        KeyGestureConfirmInfo keyGestureConfirmInfo = (KeyGestureConfirmInfo) pair.getSecond();
        if (keyGestureConfirmInfo == null || keyGestureDialogStartable.dialogType != keyGestureConfirmInfo.getKeyGestureType() || (componentSystemUIDialog = keyGestureDialogStartable.currentDialog) == null) {
            return;
        }
        componentSystemUIDialog.dismiss();
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentDialog$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getDialogType$annotations() {
    }

    public final void FormattedDialogContent(List list, Composer composer, int i) {
        Composer composer2;
        Iterator it;
        int i2;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(150381800);
        int i3 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2);
        boolean z = true;
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(150381800, i3, -1, "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.FormattedDialogContent (KeyGestureDialogStartable.kt:361)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composerStartRestartGroup.startReplaceGroup(-1481490819);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DialogContentSection dialogContentSection = (DialogContentSection) it2.next();
                Modifier.Companion companion3 = Modifier.Companion;
                SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion3, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
                CharSequence heading = dialogContentSection.getHeading();
                if (heading == null) {
                    composerStartRestartGroup.startReplaceGroup(158895940);
                    composerStartRestartGroup.endReplaceGroup();
                    it = it2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(158895941);
                    Composer composer4 = composerStartRestartGroup;
                    it = it2;
                    TextKt.m1734TextNvy7gAk(heading.toString(), null, 0L, null, 0L, null, FontWeight.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, i4).getBodyLarge(), composer4, 1572864, 0, 131006);
                    composerStartRestartGroup = composer4;
                    SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion3, Dp.m4514constructorimpl(4.0f)), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                CharSequence message = dialogContentSection.getMessage();
                if (message == null) {
                    composerStartRestartGroup.startReplaceGroup(159221533);
                    composerStartRestartGroup.endReplaceGroup();
                    composer3 = composerStartRestartGroup;
                    i2 = 0;
                } else {
                    composerStartRestartGroup.startReplaceGroup(159221534);
                    i2 = 0;
                    composer3 = composerStartRestartGroup;
                    TextKt.m1734TextNvy7gAk(message.toString(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composer3, 0, 0, 131070);
                    composer3.endReplaceGroup();
                }
                it2 = it;
                composerStartRestartGroup = composer3;
                i4 = i2;
                z = true;
            }
            composer2 = composerStartRestartGroup;
            if (ChangeSize$$ExternalSyntheticOutline0.m(composer2)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            KeyGestureDialogStartable$$ExternalSyntheticLambda3 keyGestureDialogStartable$$ExternalSyntheticLambda3 = new KeyGestureDialogStartable$$ExternalSyntheticLambda3(1);
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$0 = this;
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$1 = list;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(keyGestureDialogStartable$$ExternalSyntheticLambda3);
        }
    }

    /* renamed from: TextWithIcon-cbXALmg, reason: not valid java name */
    public final void m5445TextWithIconcbXALmg(CharSequence charSequence, int i, TextAlign textAlign, Composer composer, int i2) {
        Composer composer2;
        AnnotatedString annotatedString;
        TextAlign textAlign2 = textAlign;
        Composer composerStartRestartGroup = composer.startRestartGroup(1538090905);
        int i3 = i2 | (composerStartRestartGroup.changedInstance(charSequence) ? 4 : 2) | (composerStartRestartGroup.changed(i) ? 32 : 16) | (composerStartRestartGroup.changed(textAlign2) ? 256 : 128) | (composerStartRestartGroup.changedInstance(this) ? 2048 : 1024);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1538090905, i3, -1, "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.TextWithIcon (KeyGestureDialogStartable.kt:410)");
            }
            Placeholder placeholder = new Placeholder(TextUnitKt.getSp(20), TextUnitKt.getSp(20), PlaceholderVerticalAlign.Companion.m4174getTextCenterJ6kI3mc());
            KeyGestureDialogStartable$$ExternalSyntheticLambda9 keyGestureDialogStartable$$ExternalSyntheticLambda9 = new KeyGestureDialogStartable$$ExternalSyntheticLambda9();
            keyGestureDialogStartable$$ExternalSyntheticLambda9.f$0 = i;
            VarHandle.storeStoreFence();
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(ICON_INLINE_CONTENT_ID, new InlineTextContent(placeholder, ComposableLambdaKt.rememberComposableLambda(1337723769, true, keyGestureDialogStartable$$ExternalSyntheticLambda9, composerStartRestartGroup, 54))));
            Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
            if (spanned == null) {
                annotatedString = new AnnotatedString(charSequence.toString());
            } else {
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                AnnotatedString.Builder builder = new AnnotatedString.Builder();
                Iterator it = ArrayIteratorKt.iterator(annotationArr);
                while (it.hasNext()) {
                    Annotation annotation = (Annotation) it.next();
                    if (Intrinsics.areEqual(annotation.getKey(), PictorialAppInfo.ID) && Intrinsics.areEqual(annotation.getValue(), "action_key_icon")) {
                        int spanStart = spanned.getSpanStart(annotation);
                        int spanEnd = spanned.getSpanEnd(annotation);
                        builder.append(spanned.subSequence(i4, spanStart).toString());
                        InlineTextContentKt.appendInlineContent(builder, ICON_INLINE_CONTENT_ID, "�");
                        i4 = spanEnd;
                    }
                }
                if (i4 < spanned.length()) {
                    builder.append(spanned.subSequence(i4, spanned.length()).toString());
                }
                annotatedString = builder.toAnnotatedString();
            }
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new KeyGestureDialogStartable$$ExternalSyntheticLambda10();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1735TextZ58ophY(annotatedString, SemanticsModifierKt.semantics(companion, true, (Function1) objRememberedValue), 0L, null, 0L, null, null, null, 0L, null, textAlign, 0L, 0, false, 0, 0, mapMapOf, null, null, composer2, 0, (i3 >> 6) & 14, 457724);
            textAlign2 = textAlign;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            KeyGestureDialogStartable$$ExternalSyntheticLambda11 keyGestureDialogStartable$$ExternalSyntheticLambda11 = new KeyGestureDialogStartable$$ExternalSyntheticLambda11();
            keyGestureDialogStartable$$ExternalSyntheticLambda11.f$0 = this;
            keyGestureDialogStartable$$ExternalSyntheticLambda11.f$1 = charSequence;
            keyGestureDialogStartable$$ExternalSyntheticLambda11.f$2 = i;
            keyGestureDialogStartable$$ExternalSyntheticLambda11.f$3 = textAlign2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(keyGestureDialogStartable$$ExternalSyntheticLambda11);
        }
    }

    @VisibleForTesting
    public final void createDialog(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        if (this.currentDialog == null && keyGestureConfirmInfo != null) {
            Context contextCreateDisplayContext = this.context;
            if (contextCreateDisplayContext.getDisplayId() != keyGestureConfirmInfo.getDisplayId()) {
                int displayId = keyGestureConfirmInfo.getDisplayId();
                Display display = this.displayRepository.getDisplay(displayId);
                if (display == null) {
                    ChildHelper$$ExternalSyntheticOutline0.m(displayId, "Unable to open dialog on display ", ": display not found - will fallback to default display", TAG);
                } else {
                    contextCreateDisplayContext = this.context.createDisplayContext(display);
                }
            }
            Context context = contextCreateDisplayContext;
            int keyGestureType = keyGestureConfirmInfo.getKeyGestureType();
            KeyGestureDialogInteractor keyGestureDialogInteractor = this.interactor;
            BaseDialogDelegate defaultDialogDelegate = keyGestureType != 63 ? keyGestureType != 72 ? new DefaultDialogDelegate(keyGestureDialogInteractor) : new MagnifyMagnificationDialogDelegate(keyGestureDialogInteractor) : new ScreenReaderDialogDelegate(context, keyGestureDialogInteractor);
            SystemUIDialogFactory systemUIDialogFactory = this.dialogFactory;
            KeyGestureDialogStartable$$ExternalSyntheticLambda0 keyGestureDialogStartable$$ExternalSyntheticLambda0 = new KeyGestureDialogStartable$$ExternalSyntheticLambda0();
            keyGestureDialogStartable$$ExternalSyntheticLambda0.f$0 = keyGestureConfirmInfo;
            keyGestureDialogStartable$$ExternalSyntheticLambda0.f$1 = this;
            keyGestureDialogStartable$$ExternalSyntheticLambda0.f$2 = defaultDialogDelegate;
            VarHandle.storeStoreFence();
            ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(1542659854, true, keyGestureDialogStartable$$ExternalSyntheticLambda0), 126);
            this.currentDialog = componentSystemUIDialogCreate$default;
            if (componentSystemUIDialogCreate$default != null) {
                this.dialogType = keyGestureConfirmInfo.getKeyGestureType();
                defaultDialogDelegate.onDialogCreated(keyGestureConfirmInfo);
                KeyGestureDialogStartable$createDialog$2$1 keyGestureDialogStartable$createDialog$2$1 = new KeyGestureDialogStartable$createDialog$2$1();
                keyGestureDialogStartable$createDialog$2$1.$delegate = defaultDialogDelegate;
                keyGestureDialogStartable$createDialog$2$1.$keyGestureConfirmInfo = keyGestureConfirmInfo;
                VarHandle.storeStoreFence();
                componentSystemUIDialogCreate$default.setOnCancelListener(keyGestureDialogStartable$createDialog$2$1);
                KeyGestureDialogStartable$createDialog$2$2 keyGestureDialogStartable$createDialog$2$2 = new KeyGestureDialogStartable$createDialog$2$2();
                keyGestureDialogStartable$createDialog$2$2.$delegate = defaultDialogDelegate;
                keyGestureDialogStartable$createDialog$2$2.$keyGestureConfirmInfo = keyGestureConfirmInfo;
                keyGestureDialogStartable$createDialog$2$2.this$0 = this;
                VarHandle.storeStoreFence();
                componentSystemUIDialogCreate$default.setOnDismissListener(keyGestureDialogStartable$createDialog$2$2);
                componentSystemUIDialogCreate$default.show();
            }
        }
    }

    public final ComponentSystemUIDialog getCurrentDialog() {
        return this.currentDialog;
    }

    public final int getDialogType() {
        return this.dialogType;
    }

    public final void setCurrentDialog(ComponentSystemUIDialog componentSystemUIDialog) {
        this.currentDialog = componentSystemUIDialog;
    }

    public final void setDialogType(int i) {
        this.dialogType = i;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
    }
}
