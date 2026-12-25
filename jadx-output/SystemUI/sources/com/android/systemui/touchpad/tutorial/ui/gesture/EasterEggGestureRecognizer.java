package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EasterEggGestureRecognizer implements GestureRecognizer {
    public static final Companion Companion = new Companion();
    public int circleCount;
    public float cumulativeAngle;
    private Float lastAngle;
    private Function1 gestureStateChangedCallback = new EasterEggGestureRecognizer$$ExternalSyntheticLambda0(0);
    private Point last = new Point(0.0f, 0.0f);
    private final List<Point> points = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Point {
        public final float x;
        public final float y;

        public Point(float f, float f2) {
            this.x = f;
            this.y = f2;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }
    }

    public static double distanceBetween(Point point, Point point2) {
        return Math.sqrt(Math.pow(point.getY() - point2.getY(), 2.0d) + Math.pow(point.getX() - point2.getX(), 2.0d));
    }

    @Override // java.util.function.Consumer
    public void accept(MotionEvent motionEvent) {
        if (GestureRecognizerKt.isTwoFingerSwipe(motionEvent)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.cumulativeAngle = 0.0f;
                this.lastAngle = null;
                this.circleCount = 0;
                this.points.clear();
                this.last = new Point(motionEvent.getX(), motionEvent.getY());
                this.points.add(new Point(motionEvent.getX(), motionEvent.getY()));
                return;
            }
            if (action == 1) {
                if (this.circleCount >= 3) {
                    List<Point> list = this.points;
                    List<Point> list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Float.valueOf(((Point) it.next()).getX()));
                    }
                    float fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Float.valueOf(((Point) it2.next()).getY()));
                    }
                    Point point = new Point(fAverageOfFloat, (float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList2));
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(Double.valueOf(distanceBetween((Point) it3.next(), point)));
                    }
                    float fAverageOfDouble = (float) CollectionsKt___CollectionsKt.averageOfDouble(arrayList3);
                    Iterator<Point> it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            this.gestureStateChangedCallback.invoke(GestureState.Finished.INSTANCE);
                            break;
                        } else if (Math.abs(distanceBetween(it4.next(), point) - fAverageOfDouble) > 0.7f * fAverageOfDouble) {
                            break;
                        }
                    }
                }
                this.cumulativeAngle = 0.0f;
                this.lastAngle = null;
                this.circleCount = 0;
                this.points.clear();
                return;
            }
            if (action != 2) {
                if (action != 3) {
                    return;
                }
                this.cumulativeAngle = 0.0f;
                this.lastAngle = null;
                this.circleCount = 0;
                this.points.clear();
                return;
            }
            Point point2 = new Point(motionEvent.getX(), motionEvent.getY());
            this.points.add(point2);
            if (distanceBetween(this.last, point2) > 10.0d) {
                Point point3 = this.last;
                float fAtan2 = (float) Math.atan2(point2.getY() - point3.getY(), point2.getX() - point3.getX());
                Float f = this.lastAngle;
                if (f == null) {
                    this.lastAngle = Float.valueOf(fAtan2);
                    return;
                }
                float fFloatValue = fAtan2 - f.floatValue();
                float f2 = this.cumulativeAngle;
                double d = fFloatValue;
                if (d > 3.141592653589793d) {
                    fFloatValue -= 6.2831855f;
                } else if (d < -3.141592653589793d) {
                    fFloatValue += 6.2831855f;
                }
                this.cumulativeAngle = f2 + fFloatValue;
                this.lastAngle = Float.valueOf(fAtan2);
                this.last = point2;
                if (this.cumulativeAngle >= 6.283185307179586d) {
                    this.cumulativeAngle = 0.0f;
                    this.circleCount++;
                }
            }
        }
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public void addGestureStateCallback(Function1 function1) {
        this.gestureStateChangedCallback = function1;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void clearGestureStateCallback() {
        this.gestureStateChangedCallback = new EasterEggGestureRecognizer$$ExternalSyntheticLambda0(1);
    }
}
