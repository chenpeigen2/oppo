package com.android.wm.shell.shared.multiinstance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.window.TaskSnapshot;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.R;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ManageWindowsViewContainer {
    public static final Companion Companion = new Companion(null);
    public static final int MANAGE_WINDOWS_MINIMUM_ADDITIONAL_INSTANCES = 1;
    private final Context context;
    private final int menuBackgroundColor;
    public ManageWindowsView menuView;

    public ManageWindowsViewContainer(Context context, int i) {
        this.context = context;
        this.menuBackgroundColor = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateClose$lambda$4(ManageWindowsViewContainer manageWindowsViewContainer) {
        manageWindowsViewContainer.removeFromContainer();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void animateOpen$default(ManageWindowsViewContainer manageWindowsViewContainer, Function0 function0, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: animateOpen");
            return;
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        manageWindowsViewContainer.animateOpen(function0);
    }

    public abstract void addToContainer(ManageWindowsView manageWindowsView);

    public final void animateClose() {
        ManageWindowsView menuView = getMenuView();
        ManageWindowsViewContainer$$ExternalSyntheticLambda0 manageWindowsViewContainer$$ExternalSyntheticLambda0 = new ManageWindowsViewContainer$$ExternalSyntheticLambda0();
        manageWindowsViewContainer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        menuView.animateClose(manageWindowsViewContainer$$ExternalSyntheticLambda0);
    }

    public final void animateOpen(Function0 function0) {
        getMenuView().animateOpen(function0);
    }

    public final ManageWindowsView createAndShowMenuView(List<Pair<Integer, Bitmap>> list, Function1 function1, Function0 function0) {
        ManageWindowsView manageWindowsView = new ManageWindowsView(this.context, this.menuBackgroundColor);
        manageWindowsView.setOnOutsideClickListener(function0);
        manageWindowsView.setOnIconClickListener(function1);
        manageWindowsView.generateIconViews(list);
        setMenuView(manageWindowsView);
        addToContainer(getMenuView());
        return getMenuView();
    }

    public final ManageWindowsView createMenu(List<? extends Pair<Integer, ? extends TaskSnapshot>> list, Function1 function1, Function0 function0) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Pair) obj).getSecond() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj2;
            int iIntValue = ((Number) pair.component1()).intValue();
            TaskSnapshot taskSnapshot = (TaskSnapshot) pair.component2();
            taskSnapshot.getClass();
            Bitmap bitmapWrapToBitmap = taskSnapshot.wrapToBitmap();
            taskSnapshot.closeBuffer();
            arrayList2.add(TuplesKt.to(Integer.valueOf(iIntValue), bitmapWrapToBitmap));
        }
        return createAndShowMenuView(arrayList2, function1, function0);
    }

    public final Context getContext() {
        return this.context;
    }

    public final ManageWindowsView getMenuView() {
        ManageWindowsView manageWindowsView = this.menuView;
        if (manageWindowsView != null) {
            return manageWindowsView;
        }
        return null;
    }

    public abstract void removeFromContainer();

    public final void setMenuView(ManageWindowsView manageWindowsView) {
        this.menuView = manageWindowsView;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ManageWindowsView {
        public static final Companion Companion = new Companion(null);
        private static final float ICON_HEIGHT_DP = 127.5f;
        private static final float ICON_MARGIN_DP = 16.0f;
        private static final float ICON_RADIUS_DP = 16.0f;
        private static final float ICON_WIDTH_DP = 204.0f;
        private static final long MENU_ALPHA_ANIM_DELAY = 50;
        private static final long MENU_ALPHA_ANIM_DURATION = 100;
        private static final long MENU_BOUNDS_ANIM_DURATION = 200;
        private static final float MENU_BOUNDS_FULL_SCALE = 1.0f;
        private static final float MENU_BOUNDS_SHRUNK_SCALE = 0.8f;
        private static final float MENU_ELEVATION_DP = 1.0f;
        private static final float MENU_FULL_ALPHA = 1.0f;
        private static final int MENU_MAX_ICONS_PER_ROW = 3;
        private static final int MENU_MAX_ROWS_BEFORE_SCROLL = 2;
        private static final float MENU_RADIUS_DP = 26.0f;
        private static final float MENU_START_ALPHA = 0.0f;
        private final Context context;
        private final LinearLayout menuBaseView;
        private int menuWidth;
        private Function1 onIconClickListener;
        private Function0 onOutsideClickListener;
        private int scrollableMenuHeight;
        private final ScrollView scrollableMenuView;
        private final List<Animator> animators = new ArrayList();
        private final List<ImageView> iconViews = new ArrayList();

        public ManageWindowsView(Context context, int i) {
            this.context = context;
            ScrollView scrollView = new ScrollView(context);
            scrollView.setVerticalScrollBarEnabled(false);
            this.scrollableMenuView = scrollView;
            LinearLayout linearLayout = new LinearLayout(context);
            this.menuBaseView = linearLayout;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2);
            layoutParams.flags = 262152;
            scrollView.addView(linearLayout, layoutParams);
            linearLayout.setOrientation(1);
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            final float dimensionPixelSize = getDimensionPixelSize(MENU_RADIUS_DP);
            float[] fArr = new float[8];
            for (int i2 = 0; i2 < 8; i2++) {
                fArr[i2] = dimensionPixelSize;
            }
            shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(i);
            this.scrollableMenuView.setAlpha(0.0f);
            this.scrollableMenuView.setBackground(shapeDrawable);
            this.scrollableMenuView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer.ManageWindowsView.2
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimensionPixelSize);
                }
            });
            this.scrollableMenuView.setClipToOutline(true);
            this.scrollableMenuView.setElevation(getDimensionPixelSize(1.0f));
            this.scrollableMenuView.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer.ManageWindowsView.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    Function0 onOutsideClickListener;
                    if (motionEvent.getActionMasked() != 4 || (onOutsideClickListener = ManageWindowsView.this.getOnOutsideClickListener()) == null) {
                        return false;
                    }
                    onOutsideClickListener.invoke();
                    return false;
                }
            });
        }

        public static /* synthetic */ void animateOpen$default(ManageWindowsView manageWindowsView, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            manageWindowsView.animateOpen(function0);
        }

        private final void animateView(View view, float f, float f2, float f3, float f4, long j) {
            List<Animator> list = this.animators;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f, f2);
            objectAnimatorOfFloat.setDuration(200L);
            list.add(objectAnimatorOfFloat);
            List<Animator> list2 = this.animators;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, f, f2);
            objectAnimatorOfFloat2.setDuration(200L);
            list2.add(objectAnimatorOfFloat2);
            List<Animator> list3 = this.animators;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f3, f4);
            objectAnimatorOfFloat3.setDuration(100L);
            objectAnimatorOfFloat3.setStartDelay(j);
            list3.add(objectAnimatorOfFloat3);
        }

        public static /* synthetic */ void animateView$default(ManageWindowsView manageWindowsView, View view, float f, float f2, float f3, float f4, long j, int i, Object obj) {
            manageWindowsView.animateView(view, f, f2, f3, f4, (i & 32) != 0 ? 0L : j);
        }

        private final AnimatorSet createAnimatorSet() {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(this.animators);
            this.animators.clear();
            return animatorSet;
        }

        private final Bitmap cropBitmap(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f = width;
            float f2 = height;
            float f3 = f2 * 1.6f;
            if (f > f3) {
                return Bitmap.createBitmap(bitmap, (int) ((f - f3) / 2.0f), 0, (int) f3, height);
            }
            float f4 = f / 1.6f;
            return Bitmap.createBitmap(bitmap, 0, (int) ((f2 - f4) / 2.0f), width, (int) f4);
        }

        private final float getDimensionPixelSize(float f) {
            return RowView$$ExternalSyntheticOutline0.m(this.context, 1, f);
        }

        public final void animateClose(final Function0 function0) {
            animateView$default(this, this.scrollableMenuView, 1.0f, 0.8f, 1.0f, 0.0f, 0L, 32, null);
            Iterator<ImageView> it = this.iconViews.iterator();
            while (it.hasNext()) {
                animateView(it.next(), 1.0f, 0.8f, 1.0f, 0.0f, MENU_ALPHA_ANIM_DELAY);
            }
            AnimatorSet animatorSetCreateAnimatorSet = createAnimatorSet();
            animatorSetCreateAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer$ManageWindowsView$animateClose$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    function0.invoke();
                }
            });
            animatorSetCreateAnimatorSet.start();
        }

        public final void animateOpen(final Function0 function0) {
            animateView$default(this, this.scrollableMenuView, 0.8f, 1.0f, 0.0f, 1.0f, 0L, 32, null);
            Iterator<ImageView> it = this.iconViews.iterator();
            while (it.hasNext()) {
                animateView(it.next(), 0.8f, 1.0f, 0.0f, 1.0f, MENU_ALPHA_ANIM_DELAY);
            }
            AnimatorSet animatorSetCreateAnimatorSet = createAnimatorSet();
            if (function0 != null) {
                animatorSetCreateAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer$ManageWindowsView$animateOpen$1$1$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        function0.invoke();
                    }
                });
            }
            animatorSetCreateAnimatorSet.start();
        }

        public final void generateIconViews(List<Pair<Integer, Bitmap>> list) {
            int i = 0;
            this.menuWidth = 0;
            this.menuBaseView.removeAllViews();
            float dimensionPixelSize = getDimensionPixelSize(ICON_HEIGHT_DP);
            float dimensionPixelSize2 = getDimensionPixelSize(ICON_WIDTH_DP);
            final float dimensionPixelSize3 = getDimensionPixelSize(16.0f);
            float dimensionPixelSize4 = getDimensionPixelSize(16.0f);
            Iterator<T> it = list.iterator();
            int i2 = 0;
            LinearLayout linearLayout = null;
            while (it.hasNext()) {
                int i3 = i2 + 1;
                Pair pair = (Pair) it.next();
                final int iIntValue = ((Number) pair.getFirst()).intValue();
                Bitmap bitmap = (Bitmap) pair.getSecond();
                if (i2 % 3 == 0) {
                    linearLayout = new LinearLayout(this.context);
                    linearLayout.setOrientation(i);
                    this.menuBaseView.addView(linearLayout);
                    int i4 = (int) (dimensionPixelSize + dimensionPixelSize4);
                    if (i2 < 6) {
                        this.scrollableMenuHeight += i4;
                    }
                }
                Bitmap bitmapCropBitmap = bitmap != null ? cropBitmap(bitmap) : null;
                Bitmap bitmapCreateScaledBitmap = bitmapCropBitmap != null ? Bitmap.createScaledBitmap(bitmapCropBitmap, (int) dimensionPixelSize2, (int) dimensionPixelSize, true) : null;
                ImageView imageView = new ImageView(this.context);
                imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer$ManageWindowsView$generateIconViews$1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimensionPixelSize3);
                    }
                });
                imageView.setClipToOutline(true);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setContentDescription(this.context.getResources().getString(R.string.manage_windows_icon_text, Integer.valueOf(i3)));
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer$ManageWindowsView$generateIconViews$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Function1 onIconClickListener = this.this$0.getOnIconClickListener();
                        if (onIconClickListener != null) {
                            onIconClickListener.invoke(Integer.valueOf(iIntValue));
                        }
                    }
                });
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) dimensionPixelSize2, (int) dimensionPixelSize);
                int i5 = (int) dimensionPixelSize4;
                marginLayoutParams.setMarginStart(i5);
                marginLayoutParams.topMargin = i5;
                imageView.setLayoutParams(marginLayoutParams);
                if (i2 < 3) {
                    this.menuWidth += (int) (dimensionPixelSize2 + dimensionPixelSize4);
                }
                if (linearLayout != null) {
                    linearLayout.addView(imageView);
                }
                imageView.setAlpha(0.0f);
                this.iconViews.add(imageView);
                imageView.setImageBitmap(bitmapCreateScaledBitmap);
                i2 = i3;
                i = 0;
            }
            int i6 = (int) dimensionPixelSize4;
            this.menuWidth += i6;
            this.scrollableMenuHeight += i6;
        }

        public final int getMenuWidth() {
            return this.menuWidth;
        }

        public final Function1 getOnIconClickListener() {
            return this.onIconClickListener;
        }

        public final Function0 getOnOutsideClickListener() {
            return this.onOutsideClickListener;
        }

        public final int getScrollableMenuHeight() {
            return this.scrollableMenuHeight;
        }

        public final ScrollView getScrollableMenuView() {
            return this.scrollableMenuView;
        }

        public final void setMenuWidth(int i) {
            this.menuWidth = i;
        }

        public final void setOnIconClickListener(Function1 function1) {
            this.onIconClickListener = function1;
        }

        public final void setOnOutsideClickListener(Function0 function0) {
            this.onOutsideClickListener = function0;
        }

        public final void setScrollableMenuHeight(int i) {
            this.scrollableMenuHeight = i;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
