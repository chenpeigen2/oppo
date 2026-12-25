package androidx.core.view.insets;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.insets.Protection;
import androidx.core.view.insets.SystemBarStateMonitor;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ProtectionLayout extends FrameLayout {
    public static final Object PROTECTION_VIEW = new Object();
    public ProtectionGroup mGroup;
    public final List mProtections;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.view.insets.ProtectionLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements Protection.Attributes.Callback {
        public /* synthetic */ FrameLayout.LayoutParams val$params;
        public /* synthetic */ View val$view;
    }

    public ProtectionLayout(Context context, List list) {
        super(context);
        this.mProtections = new ArrayList();
        setProtections(list);
    }

    private SystemBarStateMonitor getOrInstallSystemBarStateMonitor() {
        View childAt;
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof SystemBarStateMonitor) {
            return (SystemBarStateMonitor) tag;
        }
        SystemBarStateMonitor systemBarStateMonitor = new SystemBarStateMonitor();
        systemBarStateMonitor.mCallbacks = new ArrayList();
        Insets insets = Insets.NONE;
        systemBarStateMonitor.mInsets = insets;
        systemBarStateMonitor.mInsetsIgnoringVisibility = insets;
        Drawable background = viewGroup.getBackground();
        systemBarStateMonitor.mColorHint = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        SystemBarStateMonitor.AnonymousClass1 anonymousClass1 = new View(viewGroup.getContext()) { // from class: androidx.core.view.insets.SystemBarStateMonitor.1
            public final /* synthetic */ ViewGroup val$rootView;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Context context, ViewGroup viewGroup2) {
                super(context);
                viewGroup = viewGroup2;
            }

            @Override // android.view.View
            public final void onConfigurationChanged(Configuration configuration) {
                Drawable background2 = viewGroup.getBackground();
                int color = background2 instanceof ColorDrawable ? ((ColorDrawable) background2).getColor() : 0;
                SystemBarStateMonitor systemBarStateMonitor2 = SystemBarStateMonitor.this;
                if (systemBarStateMonitor2.mColorHint != color) {
                    systemBarStateMonitor2.mColorHint = color;
                    for (int size = systemBarStateMonitor2.mCallbacks.size() - 1; size >= 0; size--) {
                        ProtectionGroup protectionGroup = (ProtectionGroup) SystemBarStateMonitor.this.mCallbacks.get(size);
                        for (int size2 = protectionGroup.mProtections.size() - 1; size2 >= 0; size2--) {
                            ((Protection) protectionGroup.mProtections.get(size2)).dispatchColorHint(color);
                        }
                    }
                }
            }
        };
        systemBarStateMonitor.mDetector = anonymousClass1;
        anonymousClass1.setVisibility(8);
        anonymousClass1.setWillNotDraw(true);
        SystemBarStateMonitor$$ExternalSyntheticLambda0 systemBarStateMonitor$$ExternalSyntheticLambda0 = new SystemBarStateMonitor$$ExternalSyntheticLambda0();
        systemBarStateMonitor$$ExternalSyntheticLambda0.f$0 = systemBarStateMonitor;
        VarHandle.storeStoreFence();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(anonymousClass1, systemBarStateMonitor$$ExternalSyntheticLambda0);
        ViewCompat.setWindowInsetsAnimationCallback(anonymousClass1, new WindowInsetsAnimationCompat.Callback() { // from class: androidx.core.view.insets.SystemBarStateMonitor.2
            public final HashMap mAnimationSidesMap = new HashMap();

            public AnonymousClass2() {
            }

            @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
            public final void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
                if ((windowInsetsAnimationCompat.getTypeMask() & 519) != 0) {
                    this.mAnimationSidesMap.remove(windowInsetsAnimationCompat);
                    SystemBarStateMonitor systemBarStateMonitor2 = SystemBarStateMonitor.this;
                    for (int size = systemBarStateMonitor2.mCallbacks.size() - 1; size >= 0; size--) {
                        ProtectionGroup protectionGroup = (ProtectionGroup) systemBarStateMonitor2.mCallbacks.get(size);
                        int i = protectionGroup.mAnimationCount;
                        boolean z = i > 0;
                        int i2 = i - 1;
                        protectionGroup.mAnimationCount = i2;
                        if (z && i2 == 0) {
                            protectionGroup.updateInsets();
                        }
                    }
                }
            }

            @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
            public final void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
                if ((windowInsetsAnimationCompat.getTypeMask() & 519) != 0) {
                    SystemBarStateMonitor systemBarStateMonitor2 = SystemBarStateMonitor.this;
                    for (int size = systemBarStateMonitor2.mCallbacks.size() - 1; size >= 0; size--) {
                        ((ProtectionGroup) systemBarStateMonitor2.mCallbacks.get(size)).mAnimationCount++;
                    }
                }
            }

            @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
            public final WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
                RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
                int i = 0;
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) list.get(size);
                    Integer num = (Integer) this.mAnimationSidesMap.get(windowInsetsAnimationCompat);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        float alpha = windowInsetsAnimationCompat.getAlpha();
                        if ((iIntValue & 1) != 0) {
                            rectF.left = alpha;
                        }
                        if ((iIntValue & 2) != 0) {
                            rectF.top = alpha;
                        }
                        if ((iIntValue & 4) != 0) {
                            rectF.right = alpha;
                        }
                        if ((iIntValue & 8) != 0) {
                            rectF.bottom = alpha;
                        }
                        i |= iIntValue;
                    }
                }
                WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
                Insets insetsMin = Insets.min(impl.getInsets(519), impl.getInsets(64));
                SystemBarStateMonitor systemBarStateMonitor2 = SystemBarStateMonitor.this;
                for (int size2 = systemBarStateMonitor2.mCallbacks.size() - 1; size2 >= 0; size2--) {
                    ProtectionGroup protectionGroup = (ProtectionGroup) systemBarStateMonitor2.mCallbacks.get(size2);
                    Insets insets2 = protectionGroup.mInsetsIgnoringVisibility;
                    for (int size3 = protectionGroup.mProtections.size() - 1; size3 >= 0; size3--) {
                        Protection protection = (Protection) protectionGroup.mProtections.get(size3);
                        int side = protection.getSide();
                        if ((side & i) != 0) {
                            protection.setSystemVisible(true);
                            if (side == 1) {
                                int i2 = insets2.left;
                                if (i2 > 0) {
                                    protection.setSystemInsetAmount(insetsMin.left / i2);
                                }
                                protection.setSystemAlpha(rectF.left);
                            } else if (side == 2) {
                                int i3 = insets2.top;
                                if (i3 > 0) {
                                    protection.setSystemInsetAmount(insetsMin.top / i3);
                                }
                                protection.setSystemAlpha(rectF.top);
                            } else if (side == 4) {
                                int i4 = insets2.right;
                                if (i4 > 0) {
                                    protection.setSystemInsetAmount(insetsMin.right / i4);
                                }
                                protection.setSystemAlpha(rectF.right);
                            } else if (side == 8) {
                                int i5 = insets2.bottom;
                                if (i5 > 0) {
                                    protection.setSystemInsetAmount(insetsMin.bottom / i5);
                                }
                                protection.setSystemAlpha(rectF.bottom);
                            }
                        }
                    }
                }
                return windowInsetsCompat;
            }

            @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
            public final WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
                if ((windowInsetsAnimationCompat.getTypeMask() & 519) != 0) {
                    Insets upperBound = boundsCompat.getUpperBound();
                    Insets lowerBound = boundsCompat.getLowerBound();
                    int i = upperBound.left != lowerBound.left ? 1 : 0;
                    if (upperBound.top != lowerBound.top) {
                        i |= 2;
                    }
                    if (upperBound.right != lowerBound.right) {
                        i |= 4;
                    }
                    if (upperBound.bottom != lowerBound.bottom) {
                        i |= 8;
                    }
                    this.mAnimationSidesMap.put(windowInsetsAnimationCompat, Integer.valueOf(i));
                }
                return boundsCompat;
            }
        });
        int childCount = viewGroup2.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup2.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup2.isAttachedToWindow()) {
                break;
            }
            childCount--;
        }
        if (childAt == null) {
            viewGroup2.addView(anonymousClass1, 0);
        } else {
            SystemBarStateMonitor.AnonymousClass3 anonymousClass3 = new SystemBarStateMonitor.AnonymousClass3();
            anonymousClass3.val$group = viewGroup2;
            anonymousClass3.val$child = anonymousClass1;
            VarHandle.storeStoreFence();
            childAt.addOnAttachStateChangeListener(anonymousClass3);
        }
        VarHandle.storeStoreFence();
        viewGroup2.setTag(R.id.tag_system_bar_state_monitor, systemBarStateMonitor);
        return systemBarStateMonitor;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addProtectionViews() {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.insets.ProtectionLayout.addProtectionViews():void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != PROTECTION_VIEW) {
            ProtectionGroup protectionGroup = this.mGroup;
            int childCount = getChildCount() - (protectionGroup != null ? protectionGroup.mProtections.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        addProtectionViews();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeProtectionViews();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof SystemBarStateMonitor) {
            SystemBarStateMonitor systemBarStateMonitor = (SystemBarStateMonitor) tag;
            if (systemBarStateMonitor.mCallbacks.isEmpty()) {
                SystemBarStateMonitor.AnonymousClass1 anonymousClass1 = systemBarStateMonitor.mDetector;
                SystemBarStateMonitor$$ExternalSyntheticLambda1 systemBarStateMonitor$$ExternalSyntheticLambda1 = new SystemBarStateMonitor$$ExternalSyntheticLambda1();
                systemBarStateMonitor$$ExternalSyntheticLambda1.f$0 = systemBarStateMonitor;
                VarHandle.storeStoreFence();
                anonymousClass1.post(systemBarStateMonitor$$ExternalSyntheticLambda1);
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public final void removeProtectionViews() {
        ProtectionGroup protectionGroup;
        ArrayList arrayList;
        if (this.mGroup != null) {
            removeViews(getChildCount() - this.mGroup.mProtections.size(), this.mGroup.mProtections.size());
            int size = this.mGroup.mProtections.size();
            int i = 0;
            while (true) {
                protectionGroup = this.mGroup;
                if (i >= size) {
                    break;
                }
                ((Protection) protectionGroup.mProtections.get(i)).getAttributes().setCallback(null);
                i++;
            }
            if (!protectionGroup.mDisposed) {
                protectionGroup.mDisposed = true;
                protectionGroup.mMonitor.mCallbacks.remove(protectionGroup);
                int size2 = protectionGroup.mProtections.size() - 1;
                while (true) {
                    arrayList = protectionGroup.mProtections;
                    if (size2 < 0) {
                        break;
                    }
                    ((Protection) arrayList.get(size2)).setController(null);
                    size2--;
                }
                arrayList.clear();
            }
            this.mGroup = null;
        }
    }

    public void setProtections(List<Protection> list) {
        this.mProtections.clear();
        this.mProtections.addAll(list);
        if (isAttachedToWindow()) {
            addProtectionViews();
            requestApplyInsets();
        }
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mProtections = new ArrayList();
    }

    public ProtectionLayout(Context context) {
        super(context);
        this.mProtections = new ArrayList();
    }
}
