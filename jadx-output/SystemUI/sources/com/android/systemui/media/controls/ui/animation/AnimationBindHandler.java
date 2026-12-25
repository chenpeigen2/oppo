package com.android.systemui.media.controls.ui.animation;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimationBindHandler extends Animatable2.AnimationCallback {
    private Integer rebindId;
    private final List<Function0> onAnimationsComplete = new ArrayList();
    private final List<Animatable2> registrations = new ArrayList();

    public final boolean isAnimationRunning() {
        List<Animatable2> list = this.registrations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Animatable2) it.next()).isRunning()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public void onAnimationEnd(Drawable drawable) {
        super.onAnimationEnd(drawable);
        if (isAnimationRunning()) {
            return;
        }
        Iterator<T> it = this.onAnimationsComplete.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        this.onAnimationsComplete.clear();
    }

    public final void tryExecute(Function0 function0) {
        if (isAnimationRunning()) {
            this.onAnimationsComplete.add(function0);
        } else {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tryRegister(Drawable drawable) {
        if (drawable instanceof Animatable2) {
            Animatable2 animatable2 = (Animatable2) drawable;
            animatable2.registerAnimationCallback(this);
            this.registrations.add(animatable2);
        }
    }

    public final void unregisterAll() {
        Iterator<T> it = this.registrations.iterator();
        while (it.hasNext()) {
            ((Animatable2) it.next()).unregisterAnimationCallback(this);
        }
        this.registrations.clear();
    }

    public final boolean updateRebindId(Integer num) {
        Integer num2 = this.rebindId;
        if (num2 != null && num != null && Intrinsics.areEqual(num2, num)) {
            return false;
        }
        this.rebindId = num;
        return true;
    }
}
