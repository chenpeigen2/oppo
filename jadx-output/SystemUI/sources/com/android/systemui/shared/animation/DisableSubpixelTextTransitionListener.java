package com.android.systemui.shared.animation;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisableSubpixelTextTransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    private final List<WeakReference<TextView>> childrenTextViews = new ArrayList();
    public boolean isTransitionInProgress;
    private final ViewGroup rootView;

    public DisableSubpixelTextTransitionListener(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public static void getAllChildTextView(ViewGroup viewGroup, List list) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    getAllChildTextView((ViewGroup) childAt, list);
                } else if ((childAt instanceof TextView) && (((TextView) childAt).getPaintFlags() & 128) <= 0) {
                    list.add(new WeakReference(childAt));
                }
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        if (this.isTransitionInProgress) {
            this.isTransitionInProgress = false;
            String str = Trace.isTagEnabled(4096L) ? "subpixelFlagEnableForTextView" : null;
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                Iterator<T> it = this.childrenTextViews.iterator();
                while (it.hasNext()) {
                    TextView textView = (TextView) ((WeakReference) it.next()).get();
                    if (textView != null) {
                        textView.setPaintFlags(textView.getPaintFlags() & (-129));
                    }
                }
                this.childrenTextViews.clear();
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        boolean z = true;
        this.isTransitionInProgress = true;
        String str = Trace.isTagEnabled(4096L) ? "subpixelFlagSetForTextView" : null;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            String str2 = "subpixelFlagTraverseHierarchy";
            if (!Trace.isTagEnabled(4096L)) {
                str2 = null;
            }
            z2 = str2 != null;
            if (z2) {
                TraceUtilsKt.beginSlice(4096L, str2);
            }
            try {
                getAllChildTextView(this.rootView, this.childrenTextViews);
                if (z2) {
                    Trace.traceEnd(4096L);
                }
                String str3 = Trace.isTagEnabled(4096L) ? "subpixelFlagDisableForTextView" : null;
                if (str3 == null) {
                    z = false;
                }
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str3);
                }
                try {
                    Iterator<T> it = this.childrenTextViews.iterator();
                    while (it.hasNext()) {
                        TextView textView = (TextView) ((WeakReference) it.next()).get();
                        if (textView != null) {
                            textView.setPaintFlags(textView.getPaintFlags() | 128);
                        }
                    }
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            } finally {
                if (z2) {
                    Trace.traceEnd(4096L);
                }
            }
        } catch (Throwable th) {
            if (z2) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
