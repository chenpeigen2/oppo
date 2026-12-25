package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.Strings_androidKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.PopupPositionProvider;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SheetDefaultsKt {
    private static final AnimationSpec BottomSheetAnimationSpec = AnimationSpecKt.tween$default(300, 0, EasingKt.getFastOutSlowInEasing(), 2);
    public static final float DragHandleVerticalPadding = Dp.m4514constructorimpl(22.0f);
    public static final float PredictiveBackMaxScaleXDistance = Dp.m4514constructorimpl(48.0f);
    public static final float PredictiveBackMaxScaleYDistance = Dp.m4514constructorimpl(24.0f);
    public static final long PredictiveBackChildTransformOrigin = TransformOriginKt.TransformOrigin(0.5f, 0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1, reason: invalid class name */
    public final class AnonymousClass1 implements NestedScrollConnection {
        public /* synthetic */ FlingBehavior $flingBehavior;
        public /* synthetic */ Orientation $orientation;
        public /* synthetic */ SheetState $sheetState;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPostFling-RZ2iAVY */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object mo314onPostFlingRZ2iAVY(long r5, long r7, kotlin.coroutines.Continuation r9) {
            /*
                r4 = this;
                boolean r0 = r9 instanceof androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1
                if (r0 == 0) goto L13
                r0 = r9
                androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r0 = (androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r0 = new androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1
                r0.<init>(r4, r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L32
                if (r2 != r3) goto L2b
                long r5 = r0.J$0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L53
            L2b:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L32:
                kotlin.ResultKt.throwOnFailure(r9)
                androidx.compose.foundation.gestures.Orientation r9 = r4.$orientation
                androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
                if (r9 != r2) goto L40
                float r7 = androidx.compose.ui.unit.Velocity.m4602getXimpl(r7)
                goto L44
            L40:
                float r7 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r7)
            L44:
                androidx.compose.material3.SheetState r8 = r4.$sheetState
                androidx.compose.foundation.gestures.FlingBehavior r4 = r4.$flingBehavior
                r0.J$0 = r5
                r0.label = r3
                java.lang.Object r9 = r8.anchoredDrag$material3(r4, r7, r0)
                if (r9 != r1) goto L53
                return r1
            L53:
                java.lang.Number r9 = (java.lang.Number) r9
                float r4 = r9.floatValue()
                float r5 = androidx.compose.ui.unit.Velocity.m4602getXimpl(r5)
                long r4 = androidx.compose.ui.unit.VelocityKt.Velocity(r5, r4)
                androidx.compose.ui.unit.Velocity r4 = androidx.compose.ui.unit.Velocity.m4600boximpl(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt.AnonymousClass1.mo314onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPostScroll-DzOQY0M */
        public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
            if (i == NestedScrollSource.Companion.m3729getUserInputWNlRxjI()) {
                return toOffset(this.$sheetState.getAnchoredDraggableState$material3().dispatchRawDelta(Float.intBitsToFloat((int) (this.$orientation == Orientation.Horizontal ? j2 >> 32 : 4294967295L & j2))));
            }
            return Offset.Companion.m2843getZeroF1C5BW0();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPreFling-QWom1Mo */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object mo316onPreFlingQWom1Mo(long r8, kotlin.coroutines.Continuation r10) {
            /*
                r7 = this;
                androidx.compose.material3.SheetState r0 = r7.$sheetState
                boolean r1 = r10 instanceof androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1
                if (r1 == 0) goto L15
                r1 = r10
                androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r1 = (androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r1 = new androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1
                r1.<init>(r7, r10)
            L1a:
                java.lang.Object r10 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L34
                if (r3 != r4) goto L2d
                long r8 = r1.J$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L74
            L2d:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L34:
                kotlin.ResultKt.throwOnFailure(r10)
                androidx.compose.foundation.gestures.Orientation r10 = r7.$orientation
                androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Horizontal
                if (r10 != r3) goto L42
                float r10 = androidx.compose.ui.unit.Velocity.m4602getXimpl(r8)
                goto L46
            L42:
                float r10 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r8)
            L46:
                float r3 = r0.requireOffset()
                androidx.compose.foundation.gestures.AnchoredDraggableState r5 = r0.getAnchoredDraggableState$material3()
                androidx.compose.foundation.gestures.DraggableAnchors r5 = r5.getAnchors()
                androidx.compose.foundation.gestures.DefaultDraggableAnchors r5 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r5
                float r5 = r5.minPosition()
                r6 = 0
                int r6 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r6 >= 0) goto L6e
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 <= 0) goto L6e
                androidx.compose.foundation.gestures.FlingBehavior r7 = r7.$flingBehavior
                r1.J$0 = r8
                r1.label = r4
                java.lang.Object r7 = r0.anchoredDrag$material3(r7, r10, r1)
                if (r7 != r2) goto L74
                return r2
            L6e:
                androidx.compose.ui.unit.Velocity$Companion r7 = androidx.compose.ui.unit.Velocity.Companion
                long r8 = r7.m4609getZero9UxMQ8M()
            L74:
                androidx.compose.ui.unit.Velocity r7 = androidx.compose.ui.unit.Velocity.m4600boximpl(r8)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt.AnonymousClass1.mo316onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPreScroll-OzD1aCk */
        public final long mo605onPreScrollOzD1aCk(int i, long j) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (this.$orientation == Orientation.Horizontal ? j >> 32 : j & 4294967295L));
            return (fIntBitsToFloat >= 0.0f || i != NestedScrollSource.Companion.m3729getUserInputWNlRxjI()) ? Offset.Companion.m2843getZeroF1C5BW0() : toOffset(this.$sheetState.getAnchoredDraggableState$material3().dispatchRawDelta(fIntBitsToFloat));
        }

        public final long toOffset(float f) {
            Orientation orientation = this.$orientation;
            float f2 = orientation == Orientation.Horizontal ? f : 0.0f;
            if (orientation != Orientation.Vertical) {
                f = 0.0f;
            }
            return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0118  */
    /* renamed from: BottomSheet-jyqLk6I, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1592BottomSheetjyqLk6I(androidx.compose.ui.Modifier r32, androidx.compose.material3.SheetState r33, kotlin.jvm.functions.Function0 r34, float r35, boolean r36, boolean r37, kotlin.jvm.functions.Function2 r38, kotlin.jvm.functions.Function2 r39, androidx.compose.ui.graphics.Shape r40, long r41, long r43, float r45, float r46, kotlin.jvm.functions.Function3 r47, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt.m1592BottomSheetjyqLk6I(androidx.compose.ui.Modifier, androidx.compose.material3.SheetState, kotlin.jvm.functions.Function0, float, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, long, long, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /* renamed from: BottomSheetImpl-l84tTqM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1593BottomSheetImpll84tTqM(float r33, androidx.compose.ui.Modifier r34, androidx.compose.material3.SheetState r35, kotlin.jvm.functions.Function0 r36, float r37, boolean r38, androidx.compose.ui.graphics.Shape r39, long r40, long r42, float r44, float r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function3 r48, androidx.compose.runtime.Composer r49, int r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 1439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt.m1593BottomSheetImpll84tTqM(float, androidx.compose.ui.Modifier, androidx.compose.material3.SheetState, kotlin.jvm.functions.Function0, float, boolean, androidx.compose.ui.graphics.Shape, long, long, float, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(SheetState sheetState, Orientation orientation, FlingBehavior flingBehavior) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$sheetState = sheetState;
        anonymousClass1.$flingBehavior = flingBehavior;
        anonymousClass1.$orientation = orientation;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final void DragHandleWithTooltip(Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1361920385);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1361920385, i2, -1, "androidx.compose.material3.DragHandleWithTooltip (SheetDefaults.kt:850)");
            }
            String strM1938getString2EP1pXo = Strings_androidKt.m1938getString2EP1pXo(R.string.m3c_bottom_sheet_drag_handle_description, composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composer2 = composerStartRestartGroup;
            PopupPositionProvider popupPositionProviderM1853rememberTooltipPositionProviderHu5FAss = TooltipDefaults.INSTANCE.m1853rememberTooltipPositionProviderHu5FAss(TooltipAnchorPosition.Companion.m1841getAbovelOKsHw4(), 0.0f, composer2, 390, 2);
            TooltipState tooltipStateRememberTooltipState = TooltipKt.rememberTooltipState(false, false, null, composer2, 0, 7);
            SheetDefaultsKt$$ExternalSyntheticLambda10 sheetDefaultsKt$$ExternalSyntheticLambda10 = new SheetDefaultsKt$$ExternalSyntheticLambda10();
            sheetDefaultsKt$$ExternalSyntheticLambda10.f$0 = strM1938getString2EP1pXo;
            VarHandle.storeStoreFence();
            TooltipKt.TooltipBox(popupPositionProviderM1853rememberTooltipPositionProviderHu5FAss, ComposableLambdaKt.rememberComposableLambda(1497042086, true, sheetDefaultsKt$$ExternalSyntheticLambda10, composerStartRestartGroup, 54), tooltipStateRememberTooltipState, modifier, null, false, false, false, function2, composerStartRestartGroup, ((i2 << 9) & 7168) | 48 | ((i2 << 21) & 234881024), 240);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SheetDefaultsKt$$ExternalSyntheticLambda11 sheetDefaultsKt$$ExternalSyntheticLambda11 = new SheetDefaultsKt$$ExternalSyntheticLambda11();
            sheetDefaultsKt$$ExternalSyntheticLambda11.f$0 = modifier;
            sheetDefaultsKt$$ExternalSyntheticLambda11.f$1 = function2;
            sheetDefaultsKt$$ExternalSyntheticLambda11.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sheetDefaultsKt$$ExternalSyntheticLambda11);
        }
    }

    public static final float calculateSheetPredictiveBackScaleX(GraphicsLayerScope graphicsLayerScope, float f) {
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (MathHelpersKt.lerp(0.0f, Math.min(reusableGraphicsLayerScope.getDensity() * PredictiveBackMaxScaleXDistance, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final float calculateSheetPredictiveBackScaleY(GraphicsLayerScope graphicsLayerScope, float f) {
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (MathHelpersKt.lerp(0.0f, Math.min(reusableGraphicsLayerScope.getDensity() * PredictiveBackMaxScaleYDistance, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final Modifier contentPredictiveBackScaling(Modifier modifier, float f) {
        SheetDefaultsKt$$ExternalSyntheticLambda22 sheetDefaultsKt$$ExternalSyntheticLambda22 = new SheetDefaultsKt$$ExternalSyntheticLambda22();
        sheetDefaultsKt$$ExternalSyntheticLambda22.f$0 = f;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifier, sheetDefaultsKt$$ExternalSyntheticLambda22);
    }

    public static final AnimationSpec getBottomSheetAnimationSpec() {
        return BottomSheetAnimationSpec;
    }

    public static final long getPredictiveBackChildTransformOrigin() {
        return PredictiveBackChildTransformOrigin;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0159  */
    /* renamed from: rememberSheetState-AGcomas, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.SheetState m1594rememberSheetStateAGcomas(boolean r7, kotlin.jvm.functions.Function1 r8, androidx.compose.material3.SheetValue r9, boolean r10, float r11, float r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt.m1594rememberSheetStateAGcomas(boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.SheetValue, boolean, float, float, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.SheetState");
    }

    public static final Modifier sheetPredictiveBackScaling(Modifier modifier, SheetState sheetState, float f) {
        SheetDefaultsKt$$ExternalSyntheticLambda13 sheetDefaultsKt$$ExternalSyntheticLambda13 = new SheetDefaultsKt$$ExternalSyntheticLambda13();
        sheetDefaultsKt$$ExternalSyntheticLambda13.f$0 = sheetState;
        sheetDefaultsKt$$ExternalSyntheticLambda13.f$1 = f;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifier, sheetDefaultsKt$$ExternalSyntheticLambda13);
    }

    public static final Modifier verticalScaleDown(Modifier modifier, SheetState sheetState) {
        SheetDefaultsKt$$ExternalSyntheticLambda4 sheetDefaultsKt$$ExternalSyntheticLambda4 = new SheetDefaultsKt$$ExternalSyntheticLambda4(1);
        sheetDefaultsKt$$ExternalSyntheticLambda4.f$0 = sheetState;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifier, sheetDefaultsKt$$ExternalSyntheticLambda4);
    }

    public static final Modifier verticalScaleUp(Modifier modifier, SheetState sheetState) {
        SheetDefaultsKt$$ExternalSyntheticLambda4 sheetDefaultsKt$$ExternalSyntheticLambda4 = new SheetDefaultsKt$$ExternalSyntheticLambda4(0);
        sheetDefaultsKt$$ExternalSyntheticLambda4.f$0 = sheetState;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifier, sheetDefaultsKt$$ExternalSyntheticLambda4);
    }
}
