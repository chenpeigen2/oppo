package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GroupComponent extends VNode {
    private Path clipPath;
    private float[] groupMatrix;
    private Function1 invalidateListener;
    public float pivotX;
    public float pivotY;
    public float rotation;
    public float translationX;
    public float translationY;
    private final List<VNode> children = new ArrayList();
    public boolean isTintable = true;
    public long tintColor = Color.Companion.m3028getUnspecified0d7_KjU();
    private List<? extends PathNode> clipPathData = VectorKt.getEmptyPath();
    public boolean isClipPathDirty = true;
    private final Function1 wrappedListener = new Function1() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            VNode vNode = (VNode) obj;
            this.this$0.markTintForVNode(vNode);
            Function1 invalidateListener$ui = this.this$0.getInvalidateListener$ui();
            if (invalidateListener$ui != null) {
                invalidateListener$ui.invoke(vNode);
            }
            return Unit.INSTANCE;
        }
    };
    private String name = "";
    public float scaleX = 1.0f;
    public float scaleY = 1.0f;
    public boolean isMatrixDirty = true;

    private final boolean getWillClipPath() {
        return !this.clipPathData.isEmpty();
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public void draw(DrawScope drawScope) {
        if (this.isMatrixDirty) {
            float[] fArrM3091constructorimpl = this.groupMatrix;
            if (fArrM3091constructorimpl == null) {
                fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
                this.groupMatrix = fArrM3091constructorimpl;
            } else {
                Matrix.m3096resetimpl(fArrM3091constructorimpl);
            }
            Matrix.m3104translateimpl(fArrM3091constructorimpl, this.translationX + this.pivotX, this.translationY + this.pivotY);
            Matrix.m3099rotateZimpl(this.rotation, fArrM3091constructorimpl);
            Matrix.m3100scaleimpl(fArrM3091constructorimpl, this.scaleX, this.scaleY);
            Matrix.m3104translateimpl(fArrM3091constructorimpl, -this.pivotX, -this.pivotY);
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            if (getWillClipPath()) {
                Path Path = this.clipPath;
                if (Path == null) {
                    Path = AndroidPath_androidKt.Path();
                    this.clipPath = Path;
                }
                PathParserKt.toPath(this.clipPathData, Path);
            }
            this.isClipPathDirty = false;
        }
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            DrawTransform transform = canvasDrawScope$drawContext$1.getTransform();
            float[] fArr = this.groupMatrix;
            if (fArr != null) {
                ((CanvasDrawScopeKt$asDrawTransform$1) transform).mo3243transform58bKbWc(new Matrix(fArr).m3105unboximpl());
            }
            Path path = this.clipPath;
            if (getWillClipPath() && path != null) {
                ((CanvasDrawScopeKt$asDrawTransform$1) transform).mo3237clipPathmtrdDE(path, ClipOp.Companion.m2993getIntersectrtfAjoo());
            }
            List<VNode> list = this.children;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).draw(drawScope);
            }
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }

    public final List<PathNode> getClipPathData() {
        return this.clipPathData;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public Function1 getInvalidateListener$ui() {
        return this.invalidateListener;
    }

    public final String getName() {
        return this.name;
    }

    public final int getNumChildren() {
        return this.children.size();
    }

    public final float getPivotX() {
        return this.pivotX;
    }

    public final float getPivotY() {
        return this.pivotY;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    /* renamed from: getTintColor-0d7_KjU, reason: not valid java name */
    public final long m3320getTintColor0d7_KjU() {
        return this.tintColor;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    public final void insertAt(int i, VNode vNode) {
        int numChildren = getNumChildren();
        List<VNode> list = this.children;
        if (i < numChildren) {
            list.set(i, vNode);
        } else {
            list.add(vNode);
        }
        markTintForVNode(vNode);
        vNode.setInvalidateListener$ui(this.wrappedListener);
        invalidate();
    }

    /* renamed from: markTintForColor-8_81llA, reason: not valid java name */
    public final void m3321markTintForColor8_81llA(long j) {
        if (this.isTintable && j != 16) {
            long j2 = this.tintColor;
            if (j2 == 16) {
                this.tintColor = j;
                return;
            }
            String str = VectorKt.DefaultGroupName;
            if (Color.m3002getRedimpl(j2) == Color.m3002getRedimpl(j) && Color.m3001getGreenimpl(j2) == Color.m3001getGreenimpl(j) && Color.m2999getBlueimpl(j2) == Color.m2999getBlueimpl(j)) {
                return;
            }
            this.isTintable = false;
            this.tintColor = Color.Companion.m3028getUnspecified0d7_KjU();
        }
    }

    public final void markTintForVNode(VNode vNode) {
        if (!(vNode instanceof PathComponent)) {
            if (vNode instanceof GroupComponent) {
                GroupComponent groupComponent = (GroupComponent) vNode;
                if (groupComponent.isTintable && this.isTintable) {
                    m3321markTintForColor8_81llA(groupComponent.tintColor);
                    return;
                } else {
                    this.isTintable = false;
                    this.tintColor = Color.Companion.m3028getUnspecified0d7_KjU();
                    return;
                }
            }
            return;
        }
        PathComponent pathComponent = (PathComponent) vNode;
        Brush fill = pathComponent.getFill();
        if (this.isTintable && fill != null) {
            if (fill instanceof SolidColor) {
                m3321markTintForColor8_81llA(((SolidColor) fill).m3159getValue0d7_KjU());
            } else {
                this.isTintable = false;
                this.tintColor = Color.Companion.m3028getUnspecified0d7_KjU();
            }
        }
        Brush stroke = pathComponent.getStroke();
        if (this.isTintable && stroke != null) {
            if (stroke instanceof SolidColor) {
                m3321markTintForColor8_81llA(((SolidColor) stroke).m3159getValue0d7_KjU());
            } else {
                this.isTintable = false;
                this.tintColor = Color.Companion.m3028getUnspecified0d7_KjU();
            }
        }
    }

    public final void move(int i, int i2, int i3) {
        int i4 = 0;
        if (i > i2) {
            while (i4 < i3) {
                VNode vNode = this.children.get(i);
                this.children.remove(i);
                this.children.add(i2, vNode);
                i2++;
                i4++;
            }
        } else {
            while (i4 < i3) {
                VNode vNode2 = this.children.get(i);
                this.children.remove(i);
                this.children.add(i2 - 1, vNode2);
                i4++;
            }
        }
        invalidate();
    }

    public final void remove(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (i < this.children.size()) {
                this.children.get(i).setInvalidateListener$ui(null);
                this.children.remove(i);
            }
        }
        invalidate();
    }

    public final void setClipPathData(List<? extends PathNode> list) {
        this.clipPathData = list;
        this.isClipPathDirty = true;
        invalidate();
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public void setInvalidateListener$ui(Function1 function1) {
        this.invalidateListener = function1;
    }

    public final void setName(String str) {
        this.name = str;
        invalidate();
    }

    public final void setPivotX(float f) {
        this.pivotX = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public final void setPivotY(float f) {
        this.pivotY = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public final void setRotation(float f) {
        this.rotation = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public final void setScaleX(float f) {
        this.scaleX = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public final void setScaleY(float f) {
        this.scaleY = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public final void setTranslationX(float f) {
        this.translationX = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public final void setTranslationY(float f) {
        this.translationY = f;
        this.isMatrixDirty = true;
        invalidate();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.name);
        List<VNode> list = this.children;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            VNode vNode = list.get(i);
            sb.append("\t");
            sb.append(vNode.toString());
            sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        }
        return sb.toString();
    }
}
