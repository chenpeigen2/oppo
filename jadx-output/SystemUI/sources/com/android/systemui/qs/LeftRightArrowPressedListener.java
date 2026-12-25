package com.android.systemui.qs;

import android.view.KeyEvent;
import android.view.View;
import androidx.core.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LeftRightArrowPressedListener implements View.OnKeyListener, View.OnFocusChangeListener {
    public static final Companion Companion = new Companion();
    private Integer lastKeyCode = 0;
    private Consumer listener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LeftRightArrowPressedListener createAndRegisterListenerForView(View view) {
            LeftRightArrowPressedListener leftRightArrowPressedListener = new LeftRightArrowPressedListener();
            view.setOnKeyListener(leftRightArrowPressedListener);
            view.setOnFocusChangeListener(leftRightArrowPressedListener);
            return leftRightArrowPressedListener;
        }
    }

    public static final LeftRightArrowPressedListener createAndRegisterListenerForView(View view) {
        return Companion.createAndRegisterListenerForView(view);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            this.lastKeyCode = null;
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        Integer num;
        if (i != 21 && i != 22) {
            return false;
        }
        if (keyEvent.getAction() != 1 || (num = this.lastKeyCode) == null || i != num.intValue()) {
            if (keyEvent.getRepeatCount() == 0) {
                this.lastKeyCode = Integer.valueOf(i);
            }
            return true;
        }
        Consumer consumer = this.listener;
        if (consumer != null) {
            consumer.accept(Integer.valueOf(i));
        }
        this.lastKeyCode = null;
        return true;
    }

    public final void setArrowKeyPressedListener(Consumer consumer) {
        this.listener = consumer;
    }
}
