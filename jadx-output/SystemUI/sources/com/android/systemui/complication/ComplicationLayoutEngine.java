package com.android.systemui.complication;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.android.systemui.complication.Complication;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.touch.TouchInsetManager$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ComplicationLayoutEngine implements Complication.VisibilityController {
    public final Provider mComplicationMarginsProvider;
    public final Provider mDefaultDirectionalSpacingProvider;
    public boolean mDestroyed;
    public final int mFadeInDuration;
    public final int mFadeOutDuration;
    public final ConstraintLayout mLayout;
    public final HashMap mPositionDirectionMarginMapping;
    public Rect mScreenBounds;
    public final TouchInsetManager.TouchInsetSession mSession;
    public final HashMap mEntries = new HashMap();
    public final HashMap mPositions = new HashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DirectionGroup implements ViewEntry.Parent {
        public PositionGroup mParent;
        public ArrayList mViews;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Parent {
            int getDefaultDirectionalSpacing();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<ViewEntry> getViews() {
            return this.mViews;
        }

        public ViewEntry getHead() {
            if (this.mViews.isEmpty()) {
                return null;
            }
            return (ViewEntry) this.mViews.get(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Margins {
        public final int bottom;
        public final int end;
        public final int start;
        public final int top;

        public Margins(int i, int i2, int i3, int i4) {
            this.start = i;
            this.top = i2;
            this.end = i3;
            this.bottom = i4;
        }

        public static Margins combine(Margins margins, Margins margins2) {
            return new Margins(margins.start + margins2.start, margins.top + margins2.top, margins.end + margins2.end, margins.bottom + margins2.bottom);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PositionGroup implements DirectionGroup.Parent {
        public int mDefaultDirectionalSpacing;
        public HashMap mDirectionGroups;
        public HashMap mDirectionalMargins;

        /* JADX INFO: Access modifiers changed from: private */
        public ArrayList<ViewEntry> getViews() {
            ArrayList<ViewEntry> arrayList = new ArrayList<>();
            Iterator it = this.mDirectionGroups.values().iterator();
            while (it.hasNext()) {
                arrayList.addAll(((DirectionGroup) it.next()).getViews());
            }
            return arrayList;
        }

        @Override // com.android.systemui.complication.ComplicationLayoutEngine.DirectionGroup.Parent
        public int getDefaultDirectionalSpacing() {
            return this.mDefaultDirectionalSpacing;
        }

        public final void onEntriesChanged() {
            Iterator it = this.mDirectionGroups.values().iterator();
            ViewEntry viewEntry = null;
            while (it.hasNext()) {
                ViewEntry head = ((DirectionGroup) it.next()).getHead();
                if (viewEntry == null || (head != null && head.compareTo(viewEntry) > 0)) {
                    viewEntry = head;
                }
            }
            if (viewEntry == null) {
                return;
            }
            for (DirectionGroup directionGroup : this.mDirectionGroups.values()) {
                View view = viewEntry.getView();
                ArrayList arrayList = directionGroup.mViews;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ViewEntry viewEntry2 = (ViewEntry) obj;
                    viewEntry2.getClass();
                    ComplicationLayoutParams complicationLayoutParams = viewEntry2.mLayoutParams;
                    Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(((ViewGroup.LayoutParams) complicationLayoutParams).width, ((ViewGroup.LayoutParams) complicationLayoutParams).height);
                    int direction = viewEntry2.getLayoutParams().getDirection();
                    viewEntry2.getLayoutParams().getClass();
                    boolean z = view == viewEntry2.mView;
                    ComplicationLayoutParams complicationLayoutParams2 = viewEntry2.mLayoutParams;
                    ComplicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0 complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0 = new ComplicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0();
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$0 = viewEntry2;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$1 = z;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$2 = direction;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$3 = layoutParams;
                    complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0.f$4 = view;
                    VarHandle.storeStoreFence();
                    ComplicationLayoutParams.iteratePositions(complicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0, complicationLayoutParams2.mPosition);
                    ComplicationLayoutParams complicationLayoutParams3 = viewEntry2.mLayoutParams;
                    if (complicationLayoutParams3.mConstraint != -1) {
                        if (direction == 1 || direction == 2) {
                            layoutParams.matchConstraintMaxHeight = complicationLayoutParams3.getConstraint();
                        } else if (direction == 4 || direction == 8) {
                            layoutParams.matchConstraintMaxWidth = complicationLayoutParams3.getConstraint();
                        }
                    }
                    viewEntry2.mView.setLayoutParams(layoutParams);
                    view = viewEntry2.getView();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewEntry implements Comparable {
        public int mCategory;
        public ComplicationLayoutParams mLayoutParams;
        public Parent mParent;
        public TouchInsetManager.TouchInsetSession mTouchInsetSession;
        public View mView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder {
            public int mCategory;
            public ComplicationLayoutParams mLayoutParams;
            public Parent mParent;
            public TouchInsetManager.TouchInsetSession mTouchSession;
            public View mView;

            public int getCategory() {
                return this.mCategory;
            }

            public ComplicationLayoutParams getLayoutParams() {
                return this.mLayoutParams;
            }

            public Builder setParent(Parent parent) {
                this.mParent = parent;
                return this;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Parent {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public View getView() {
            return this.mView;
        }

        @Override // java.lang.Comparable
        public final int compareTo(ViewEntry viewEntry) {
            int i = viewEntry.mCategory;
            int i2 = this.mCategory;
            if (i != i2) {
                return i2 == 2 ? 1 : -1;
            }
            if (viewEntry.mLayoutParams.getWeight() != this.mLayoutParams.getWeight()) {
                return this.mLayoutParams.getWeight() > viewEntry.mLayoutParams.getWeight() ? 1 : -1;
            }
            return 0;
        }

        public ComplicationLayoutParams getLayoutParams() {
            return this.mLayoutParams;
        }
    }

    public ComplicationLayoutEngine(ConstraintLayout constraintLayout, Provider provider, Provider provider2, TouchInsetManager.TouchInsetSession touchInsetSession, int i, int i2) {
        HashMap map = new HashMap();
        this.mPositionDirectionMarginMapping = map;
        this.mScreenBounds = new Rect();
        this.mLayout = constraintLayout;
        this.mDefaultDirectionalSpacingProvider = provider;
        this.mSession = touchInsetSession;
        this.mFadeInDuration = i;
        this.mFadeOutDuration = i2;
        this.mComplicationMarginsProvider = provider2;
        updatePositionDirectionalMarginsMapping(map, (Margins) provider2.get());
    }

    public static void addToMapping(Map map, int i, int i2, Margins margins) {
        if (!map.containsKey(Integer.valueOf(i))) {
            map.put(Integer.valueOf(i), new HashMap());
        }
        ((HashMap) map.get(Integer.valueOf(i))).put(Integer.valueOf(i2), margins);
    }

    public static void updatePositionDirectionalMarginsMapping(Map map, Margins margins) {
        Margins margins2 = new Margins(margins.start, 0, 0, 0);
        Margins margins3 = new Margins(0, margins.top, 0, 0);
        Margins margins4 = new Margins(0, 0, margins.end, 0);
        Margins margins5 = new Margins(0, 0, 0, margins.bottom);
        addToMapping(map, 5, 8, margins3);
        addToMapping(map, 5, 2, margins2);
        addToMapping(map, 6, 8, margins5);
        addToMapping(map, 6, 1, margins2);
        addToMapping(map, 9, 4, margins3);
        addToMapping(map, 9, 2, margins4);
        addToMapping(map, 10, 4, margins5);
        addToMapping(map, 10, 1, margins4);
    }

    public final void removeComplication(ComplicationId complicationId) {
        ViewEntry viewEntry = (ViewEntry) this.mEntries.remove(complicationId);
        if (viewEntry == null) {
            Log.e("ComplicationLayoutEng", "could not find id:" + complicationId);
            return;
        }
        boolean z = this.mDestroyed;
        DirectionGroup directionGroup = (DirectionGroup) viewEntry.mParent;
        directionGroup.mViews.remove(viewEntry);
        directionGroup.mParent.onEntriesChanged();
        if (!z) {
            ((ViewGroup) viewEntry.mView.getParent()).removeView(viewEntry.mView);
        }
        TouchInsetManager.TouchInsetSession touchInsetSession = viewEntry.mTouchInsetSession;
        View view = viewEntry.mView;
        Executor executor = touchInsetSession.mExecutor;
        TouchInsetManager$$ExternalSyntheticLambda0 touchInsetManager$$ExternalSyntheticLambda0 = new TouchInsetManager$$ExternalSyntheticLambda0(1);
        touchInsetManager$$ExternalSyntheticLambda0.f$1 = touchInsetSession;
        touchInsetManager$$ExternalSyntheticLambda0.f$0 = view;
        VarHandle.storeStoreFence();
        executor.execute(touchInsetManager$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.complication.Complication.VisibilityController
    public void setVisibility(int i) {
        ConstraintLayout constraintLayout = this.mLayout;
        if (i == 0) {
            CrossFadeHelper.fadeIn(this.mFadeInDuration, constraintLayout);
        } else {
            CrossFadeHelper.fadeOut(constraintLayout, this.mFadeOutDuration, (Runnable) null);
        }
    }
}
