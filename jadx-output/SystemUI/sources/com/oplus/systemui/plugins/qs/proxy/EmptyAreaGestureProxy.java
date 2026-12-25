package com.oplus.systemui.plugins.qs.proxy;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EmptyAreaGestureProxy extends GestureDetector implements View.OnTouchListener {
    public EmptyAreaGestureProxy(final ViewGroup viewGroup, final Function2 function2) {
        super(viewGroup.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.oplus.systemui.plugins.qs.proxy.EmptyAreaGestureProxy.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                Function2 function22;
                ViewGroup viewGroup2 = viewGroup;
                if ((!(viewGroup2 instanceof RecyclerView) || ((RecyclerView) viewGroup2).findChildViewUnder(motionEvent.getX(), motionEvent.getY()) == null) && (function22 = function2) != null) {
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                Function2 function22;
                ViewGroup viewGroup2 = viewGroup;
                return (!(viewGroup2 instanceof RecyclerView) || ((RecyclerView) viewGroup2).findChildViewUnder(motionEvent.getX(), motionEvent.getY()) == null) && (function22 = function2) != null && ((Boolean) function22.invoke(Boolean.FALSE, motionEvent)).booleanValue();
            }
        });
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }
}
