package com.android.systemui.complication;

import android.view.View;
import androidx.constraintlayout.widget.Constraints;
import com.android.systemui.complication.ComplicationLayoutEngine;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ComplicationLayoutEngine.ViewEntry f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Constraints.LayoutParams f$3;
    public /* synthetic */ View f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ComplicationLayoutEngine.Margins margins;
        ComplicationLayoutEngine.ViewEntry viewEntry = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        Constraints.LayoutParams layoutParams = this.f$3;
        View view = this.f$4;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 4) {
                    if (iIntValue == 8) {
                        if (z || i != 4) {
                            layoutParams.endToEnd = 0;
                        } else {
                            layoutParams.endToStart = view.getId();
                        }
                    }
                } else if (z || i != 8) {
                    layoutParams.startToStart = 0;
                } else {
                    layoutParams.startToEnd = view.getId();
                }
            } else if (z || i != 1) {
                layoutParams.bottomToBottom = 0;
            } else {
                layoutParams.bottomToTop = view.getId();
            }
        } else if (z || i != 2) {
            layoutParams.topToTop = 0;
        } else {
            layoutParams.topToBottom = view.getId();
        }
        ComplicationLayoutEngine.DirectionGroup directionGroup = (ComplicationLayoutEngine.DirectionGroup) viewEntry.mParent;
        directionGroup.getClass();
        ComplicationLayoutParams layoutParams2 = viewEntry.getLayoutParams();
        ComplicationLayoutEngine.PositionGroup positionGroup = directionGroup.mParent;
        int defaultDirectionalSpacing = positionGroup.getDefaultDirectionalSpacing();
        int i2 = layoutParams2.mDirectionalSpacing;
        if (i2 != -1) {
            defaultDirectionalSpacing = i2;
        }
        ComplicationLayoutEngine.Margins margins2 = new ComplicationLayoutEngine.Margins(0, 0, 0, 0);
        if (!z) {
            int direction = viewEntry.getLayoutParams().getDirection();
            if (direction == 1) {
                margins2 = new ComplicationLayoutEngine.Margins(0, 0, 0, defaultDirectionalSpacing);
            } else if (direction == 2) {
                margins2 = new ComplicationLayoutEngine.Margins(0, defaultDirectionalSpacing, 0, 0);
            } else if (direction == 4) {
                margins2 = new ComplicationLayoutEngine.Margins(0, 0, defaultDirectionalSpacing, 0);
            } else if (direction == 8) {
                margins2 = new ComplicationLayoutEngine.Margins(defaultDirectionalSpacing, 0, 0, 0);
            }
        }
        if (z) {
            margins = new ComplicationLayoutEngine.Margins(0, 0, 0, 0);
            Iterator it = positionGroup.mDirectionalMargins.values().iterator();
            while (it.hasNext()) {
                margins = ComplicationLayoutEngine.Margins.combine((ComplicationLayoutEngine.Margins) it.next(), margins);
            }
        } else {
            margins = (ComplicationLayoutEngine.Margins) positionGroup.mDirectionalMargins.get(Integer.valueOf(viewEntry.getLayoutParams().getDirection()));
        }
        ComplicationLayoutEngine.Margins marginsCombine = ComplicationLayoutEngine.Margins.combine(margins, margins2);
        layoutParams.setMarginsRelative(marginsCombine.start, marginsCombine.top, marginsCombine.end, marginsCombine.bottom);
    }
}
