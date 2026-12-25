package com.android.systemui.keyboard.shortcut.extensions;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.oplus.transition.OplusAnimationController;
import java.util.Iterator;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutKeyExtensionsKt {
    public static final String toContentDescription(ShortcutKey shortcutKey, Context context) {
        Object next;
        Function1 function1;
        String string = context.getString(R.string.shortcut_helper_key_combinations_forward_slash);
        if (shortcutKey instanceof ShortcutKey.Text) {
            ShortcutKey.Text text = (ShortcutKey.Text) shortcutKey;
            return Intrinsics.areEqual(text.getValue(), "/") ? string : text.getValue();
        }
        if (shortcutKey instanceof ShortcutKey.Icon.ResIdIcon) {
            ShortcutKey.Icon.ResIdIcon resIdIcon = (ShortcutKey.Icon.ResIdIcon) shortcutKey;
            int drawableResId = resIdIcon.getDrawableResId();
            ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
            if (drawableResId == shortcutHelperKeys.getMetaModifierIconResId()) {
                function1 = shortcutHelperKeys.getModifierLabels().get(Integer.valueOf(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS));
            } else {
                Iterator<T> it = shortcutHelperKeys.getKeyIcons().entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Number) ((Map.Entry) next).getValue()).intValue() == resIdIcon.getDrawableResId()) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                function1 = ShortcutHelperKeys.INSTANCE.getSpecialKeyLabels().get(entry != null ? (Integer) entry.getKey() : null);
            }
            if (function1 != null) {
                return (String) function1.invoke(context);
            }
        } else if (!(shortcutKey instanceof ShortcutKey.Icon.DrawableIcon)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return null;
    }
}
