package com.android.systemui.keyboard.shortcut.data.source;

import android.view.KeyboardShortcutGroup;
import android.view.WindowManager;
import com.android.systemui.keyboard.shortcut.extensions.KeyboardShortcutGroupExtensionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppCategoriesShortcutsSource implements KeyboardShortcutGroupsSource {
    private final CoroutineDispatcher backgroundDispatcher;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.source.AppCategoriesShortcutsSource$shortcutGroups$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $deviceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$deviceId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppCategoriesShortcutsSource.this.new AnonymousClass2(this.$deviceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            KeyboardShortcutGroup applicationLaunchKeyboardShortcuts = AppCategoriesShortcutsSource.this.windowManager.getApplicationLaunchKeyboardShortcuts(this.$deviceId);
            if (applicationLaunchKeyboardShortcuts == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsJVMKt.listOf(KeyboardShortcutGroupExtensionsKt.copy(applicationLaunchKeyboardShortcuts, applicationLaunchKeyboardShortcuts.getLabel(), CollectionsKt___CollectionsKt.sortedWith(applicationLaunchKeyboardShortcuts.getItems(), new AppCategoriesShortcutsSource$shortcutGroups$2$invokeSuspend$$inlined$sortedBy$1()), applicationLaunchKeyboardShortcuts.isSystemGroup(), applicationLaunchKeyboardShortcuts.getPackageName()));
        }
    }

    public AppCategoriesShortcutsSource(WindowManager windowManager, CoroutineDispatcher coroutineDispatcher) {
        this.windowManager = windowManager;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public Object shortcutGroups(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(i, null), continuation);
    }
}
