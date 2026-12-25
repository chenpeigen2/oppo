package com.android.systemui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LogWindowBase {
    public static boolean isDebugMode;
    public static final Companion Companion = new Companion();
    private static final Paint testPaint = new Paint();
    private static final Path outPath = new Path();
    private static final String DEBUG_MODE_SETTING_KEY = "systemui_notification_debug";
    private static final String TAG = "LogWindowUtils";
    public static final float WIN_ALPHA = 0.5f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class TestPaintBoundary {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TestPaintBoundary[] $VALUES;
        public static final TestPaintBoundary NbvDraw;
        public static final TestPaintBoundary NcvOnDraw;
        public static final TestPaintBoundary NsslDispatchDraw;
        private final int color;
        private final float strokeWidth;

        static {
            TestPaintBoundary testPaintBoundary = new TestPaintBoundary("NsslDispatchDraw", 0, Color.rgb(255, 255, 0), 17.0f);
            NsslDispatchDraw = testPaintBoundary;
            TestPaintBoundary testPaintBoundary2 = new TestPaintBoundary("RowDispatchDraw", 1, Color.rgb(0, 255, 0), 15.0f);
            TestPaintBoundary testPaintBoundary3 = new TestPaintBoundary("AnvDispatchDraw", 2, Color.rgb(255, 0, 0), 13.0f);
            TestPaintBoundary testPaintBoundary4 = new TestPaintBoundary("EovDrawChild", 3, Color.rgb(0, 0, 255), 11.0f);
            TestPaintBoundary testPaintBoundary5 = new TestPaintBoundary("EovDrawChild2", 4, Color.rgb(64, 64, 64), 9.0f);
            TestPaintBoundary testPaintBoundary6 = new TestPaintBoundary("NbvOnDraw", 5, Color.rgb(255, 0, 127), 7.0f);
            TestPaintBoundary testPaintBoundary7 = new TestPaintBoundary("NbvDraw", 6, Color.rgb(255, 255, 255), 5.0f);
            NbvDraw = testPaintBoundary7;
            TestPaintBoundary testPaintBoundary8 = new TestPaintBoundary("NcvOnDraw", 7, Color.rgb(51, 255, ThemeUtilsKt.OPACITY_60), 3.0f);
            NcvOnDraw = testPaintBoundary8;
            TestPaintBoundary[] testPaintBoundaryArr = {testPaintBoundary, testPaintBoundary2, testPaintBoundary3, testPaintBoundary4, testPaintBoundary5, testPaintBoundary6, testPaintBoundary7, testPaintBoundary8};
            $VALUES = testPaintBoundaryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(testPaintBoundaryArr);
        }

        public TestPaintBoundary(String str, int i, int i2, float f) {
            this.color = i2;
            this.strokeWidth = f;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TestPaintBoundary valueOf(String str) {
            return (TestPaintBoundary) Enum.valueOf(TestPaintBoundary.class, str);
        }

        public static TestPaintBoundary[] values() {
            return (TestPaintBoundary[]) $VALUES.clone();
        }

        public final int getColor() {
            return this.color;
        }

        public final float getStrokeWidth() {
            return this.strokeWidth;
        }
    }

    public LogWindowBase(Context context) {
    }

    public static final String getDEBUG_MODE_SETTING_KEY() {
        return Companion.getDEBUG_MODE_SETTING_KEY();
    }

    public static final boolean getDebugAble() {
        return Companion.getDebugAble();
    }

    public static final String getTAG() {
        return Companion.getTAG();
    }

    public static final float getWIN_ALPHA() {
        return Companion.getWIN_ALPHA();
    }

    public static final void setDebugAble(boolean z) {
        Companion.setDebugAble(z);
    }

    public static final void setDebugMode(boolean z) {
        Companion.setDebugMode(z);
    }

    public abstract void buffLog(String str);

    public abstract void showLogText(String str);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getDEBUG_MODE_SETTING_KEY$annotations() {
        }

        public static /* synthetic */ void getDebugAble$annotations() {
        }

        public static /* synthetic */ void getTAG$annotations() {
        }

        public static /* synthetic */ void getWIN_ALPHA$annotations() {
        }

        public final String getDEBUG_MODE_SETTING_KEY() {
            return LogWindowBase.DEBUG_MODE_SETTING_KEY;
        }

        public final boolean getDebugAble() {
            return false;
        }

        public final Path getOutPath() {
            return LogWindowBase.outPath;
        }

        public final String getTAG() {
            return LogWindowBase.TAG;
        }

        public final Paint getTestPaint() {
            return LogWindowBase.testPaint;
        }

        public final float getWIN_ALPHA() {
            return LogWindowBase.WIN_ALPHA;
        }

        public final void printViewBoundary(TestPaintBoundary testPaintBoundary, Canvas canvas, Rect rect) {
            if (LogWindowBase.getDebugAble()) {
                getOutPath().reset();
                getOutPath().addRect(new RectF(rect), Path.Direction.CW);
                getTestPaint().setStyle(Paint.Style.STROKE);
                getTestPaint().setStrokeWidth(testPaintBoundary.getStrokeWidth());
                getTestPaint().setColor(testPaintBoundary.getColor());
                canvas.drawPath(getOutPath(), getTestPaint());
            }
        }

        public final void setDebugAble(boolean z) {
            Companion companion = LogWindowBase.Companion;
        }

        public final void setDebugMode(boolean z) {
            LogWindowBase.isDebugMode = z;
        }

        public final void printViewBoundary(TestPaintBoundary testPaintBoundary, Canvas canvas, Path path) {
            if (LogWindowBase.getDebugAble()) {
                getTestPaint().setStyle(Paint.Style.STROKE);
                getTestPaint().setStrokeWidth(testPaintBoundary.getStrokeWidth());
                getTestPaint().setColor(testPaintBoundary.getColor());
                canvas.drawPath(path, getTestPaint());
            }
        }
    }
}
