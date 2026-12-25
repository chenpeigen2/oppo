package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.KeyGlyphMap;
import android.view.InputDevice;
import com.android.systemui.keyboard.shortcut.shared.model.KeyCombination;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CustomShortcutCategoriesRepository$pressedKeys$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CustomShortcutCategoriesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomShortcutCategoriesRepository$pressedKeys$1(CustomShortcutCategoriesRepository customShortcutCategoriesRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = customShortcutCategoriesRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CustomShortcutCategoriesRepository$pressedKeys$1 customShortcutCategoriesRepository$pressedKeys$1 = new CustomShortcutCategoriesRepository$pressedKeys$1(this.this$0, (Continuation) obj3);
        customShortcutCategoriesRepository$pressedKeys$1.L$0 = (KeyCombination) obj;
        customShortcutCategoriesRepository$pressedKeys$1.L$1 = (InputDevice) obj2;
        return customShortcutCategoriesRepository$pressedKeys$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyCombination keyCombination = (KeyCombination) this.L$0;
        InputDevice inputDevice = (InputDevice) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ShortcutKey shortcutKey = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (inputDevice == null || keyCombination == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        KeyGlyphMap keyGlyphMap = this.this$0.inputManager.getKeyGlyphMap(inputDevice.getId());
        List<ShortcutKey> shortcutModifierKeys = this.this$0.shortcutCategoriesUtils.toShortcutModifierKeys(keyCombination.getModifiers(), keyGlyphMap);
        Integer keyCode = keyCombination.getKeyCode();
        if (keyCode != null) {
            CustomShortcutCategoriesRepository customShortcutCategoriesRepository = this.this$0;
            shortcutKey = customShortcutCategoriesRepository.shortcutCategoriesUtils.toShortcutKey(keyGlyphMap, inputDevice.getKeyCharacterMap(), keyCode.intValue(), (char) 0);
        }
        ArrayList arrayList = new ArrayList();
        if (shortcutModifierKeys != null) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, shortcutModifierKeys);
        }
        if (shortcutKey != null) {
            arrayList.add(shortcutKey);
        }
        return arrayList;
    }
}
