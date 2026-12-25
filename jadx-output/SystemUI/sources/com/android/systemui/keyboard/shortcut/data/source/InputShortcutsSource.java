package com.android.systemui.keyboard.shortcut.data.source;

import android.content.res.Resources;
import android.hardware.input.InputManager;
import android.view.WindowManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputShortcutsSource implements KeyboardShortcutGroupsSource {
    private final InputManager inputManager;
    private final Resources resources;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$shortcutGroups$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InputShortcutsSource.this.shortcutGroups(0, this);
        }
    }

    public InputShortcutsSource(Resources resources, WindowManager windowManager, InputManager inputManager) {
        this.resources = resources;
        this.windowManager = windowManager;
        this.inputManager = inputManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object shortcutGroups(int r11, kotlin.coroutines.Continuation r12) throws android.content.res.Resources.NotFoundException {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$shortcutGroups$1 r0 = (com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$shortcutGroups$1 r0 = new com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$shortcutGroups$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r10 = r0.L$0
            java.util.Collection r10 = (java.util.Collection) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto Le7
        L2e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
            android.view.KeyboardShortcutGroup r12 = new android.view.KeyboardShortcutGroup
            android.content.res.Resources r2 = r10.resources
            r4 = 2131956350(0x7f13127e, float:1.9549253E38)
            java.lang.String r2 = r2.getString(r4)
            r4 = 2
            android.view.KeyboardShortcutInfo[] r5 = new android.view.KeyboardShortcutInfo[r4]
            android.content.res.Resources r6 = r10.resources
            r7 = 2131953603(0x7f1307c3, float:1.9543682E38)
            java.lang.String r6 = r6.getString(r7)
            com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$$ExternalSyntheticLambda0 r7 = new com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$$ExternalSyntheticLambda0
            r7.<init>()
            android.view.KeyboardShortcutInfo r6 = com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoKt.shortcutInfo(r6, r7)
            r7 = 0
            r5[r7] = r6
            android.content.res.Resources r6 = r10.resources
            r8 = 2131953604(0x7f1307c4, float:1.9543684E38)
            java.lang.String r6 = r6.getString(r8)
            com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$$ExternalSyntheticLambda0 r8 = new com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$$ExternalSyntheticLambda0
            r8.<init>()
            android.view.KeyboardShortcutInfo r4 = com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoKt.shortcutInfo(r6, r8)
            r5[r3] = r4
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r5)
            java.util.Collection r4 = (java.util.Collection) r4
            android.hardware.input.InputManager r5 = r10.inputManager
            android.hardware.input.KeyGlyphMap r5 = r5.getKeyGlyphMap(r11)
            if (r5 == 0) goto La0
            int[] r5 = r5.getFunctionRowKeys()
            r6 = 317(0x13d, float:4.44E-43)
            boolean r5 = kotlin.collections.ArraysKt___ArraysKt.contains(r5, r6)
            if (r5 == 0) goto La0
            android.content.res.Resources r5 = r10.resources
            r6 = 2131953597(0x7f1307bd, float:1.954367E38)
            java.lang.String r5 = r5.getString(r6)
            com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$$ExternalSyntheticLambda0 r6 = new com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$$ExternalSyntheticLambda0
            r6.<init>()
            android.view.KeyboardShortcutInfo r5 = com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoKt.shortcutInfo(r5, r6)
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(r5)
            goto La4
        La0:
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        La4:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r4, r5)
            r12.<init>(r2, r4)
            java.util.List r12 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(r12)
            java.util.Collection r12 = (java.util.Collection) r12
            r0.L$0 = r12
            r0.I$0 = r11
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r2.<init>(r4, r3)
            r2.initCancellability()
            com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$getImeShortcutGroup$2$shortcutsReceiver$1 r3 = new com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource$getImeShortcutGroup$2$shortcutsReceiver$1
            r3.<init>()
            r3.$continuation = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            android.view.WindowManager r10 = r10.windowManager
            r10.requestImeKeyboardShortcuts(r3, r11)
            java.lang.Object r10 = r2.getResult()
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r11) goto Le1
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        Le1:
            if (r10 != r1) goto Le4
            return r1
        Le4:
            r9 = r12
            r12 = r10
            r10 = r9
        Le7:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List r10 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r10, r12)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource.shortcutGroups(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
