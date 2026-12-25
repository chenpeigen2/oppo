package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusShortcutCategoriesRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusShortcutCategoriesRepository";
    private final OplusKeyboardShortcutGroupsAdapterProvider adapterProvider;
    private final CoroutineScope backgroundScope;
    private final Flow categories;
    private final Context context;
    private final OplusShortcutInputDeviceRepository inputDeviceRepository;
    private final OplusShortcutStateRepository stateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusShortcutCategoriesRepository(Context context, OplusShortcutInputDeviceRepository oplusShortcutInputDeviceRepository, OplusKeyboardShortcutGroupsAdapterProvider oplusKeyboardShortcutGroupsAdapterProvider, OplusShortcutStateRepository oplusShortcutStateRepository, CoroutineScope coroutineScope) {
        this.context = context;
        this.inputDeviceRepository = oplusShortcutInputDeviceRepository;
        this.adapterProvider = oplusKeyboardShortcutGroupsAdapterProvider;
        this.stateRepository = oplusShortcutStateRepository;
        this.backgroundScope = coroutineScope;
        StateFlow activeInputDevice = oplusShortcutInputDeviceRepository.getActiveInputDevice();
        OplusShortcutCategoriesRepository$special$$inlined$map$1 oplusShortcutCategoriesRepository$special$$inlined$map$1 = new OplusShortcutCategoriesRepository$special$$inlined$map$1();
        oplusShortcutCategoriesRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = activeInputDevice;
        oplusShortcutCategoriesRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.categories = FlowKt.stateIn(oplusShortcutCategoriesRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getLazily(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009f -> B:24:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getKeyboardShortcutGroups(com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutCategoriesRepository r12, int r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutCategoriesRepository.access$getKeyboardShortcutGroups(com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutCategoriesRepository, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Flow getCategories() {
        return this.categories;
    }
}
