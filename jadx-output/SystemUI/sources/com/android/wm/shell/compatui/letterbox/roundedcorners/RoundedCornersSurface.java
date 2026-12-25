package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.FrameLayout;
import android.window.InputTransferToken;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.suppliers.SurfaceBuilderSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxConfiguration;
import com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersDrawableFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RoundedCornersSurface extends WindowlessWindowManager {
    private final Context context;
    private final LetterboxRoundedCornersDrawableFactory cornersFactory;
    private SurfaceControl leash;
    private View leftBottomRoundedCorner;
    private View leftTopRoundedCorner;
    private final Rect letterboxBounds;
    private final LetterboxConfiguration letterboxConfiguration;
    private final SurfaceControl parentSurface;
    private View rightBottomRoundedCorner;
    private View rightTopRoundedCorner;
    private View roundedCornersLayout;
    private final SurfaceBuilderSupplier surfaceBuilderSupplier;
    private final SyncTransactionQueue syncQueue;
    private SurfaceControlViewHost viewHost;

    public RoundedCornersSurface(Context context, Configuration configuration, SyncTransactionQueue syncTransactionQueue, SurfaceControl surfaceControl, LetterboxRoundedCornersDrawableFactory letterboxRoundedCornersDrawableFactory, LetterboxConfiguration letterboxConfiguration, SurfaceBuilderSupplier surfaceBuilderSupplier) {
        super(configuration, surfaceControl, (InputTransferToken) null);
        this.context = context;
        this.syncQueue = syncTransactionQueue;
        this.parentSurface = surfaceControl;
        this.cornersFactory = letterboxRoundedCornersDrawableFactory;
        this.letterboxConfiguration = letterboxConfiguration;
        this.surfaceBuilderSupplier = surfaceBuilderSupplier;
        this.letterboxBounds = new Rect();
        this.viewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "RoundedCornersSurface");
        View viewInflateLayout = inflateLayout();
        this.roundedCornersLayout = viewInflateLayout;
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.setView(viewInflateLayout, getRoundedCornersViewWindowLayoutParams());
        }
    }

    private final View applyCornerAttrs(View view, RoundedCornersDrawableFactory.Position position, float f, int i, Color color) {
        int i2 = (int) f;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = i;
        view.setLayoutParams(layoutParams);
        view.setBackground(this.cornersFactory.getRoundedCornerDrawable(color, position, f));
        return view;
    }

    private final WindowManager.LayoutParams getRoundedCornersViewWindowLayoutParams() {
        return getWindowLayoutParams(this.letterboxBounds.width(), this.letterboxBounds.height());
    }

    private final WindowManager.LayoutParams getWindowLayoutParams(int i, int i2) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2038, getWindowManagerLayoutParamsFlags(), -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle("RoundedCornersSurface");
        layoutParams.privateFlags |= 536870976;
        return layoutParams;
    }

    private final int getWindowManagerLayoutParamsFlags() {
        return 24;
    }

    @SuppressLint({"InflateParams"})
    private final View inflateLayout() {
        Color letterboxBackgroundColor = this.letterboxConfiguration.getLetterboxBackgroundColor();
        float letterboxActivityCornersRadius = this.letterboxConfiguration.getLetterboxActivityCornersRadius();
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.letterbox_shell_rounded_corners, (ViewGroup) null);
        this.leftTopRoundedCorner = applyCornerAttrs(viewInflate.findViewById(R.id.roundedCornerTopLeft), RoundedCornersDrawableFactory.Position.TOP_LEFT, letterboxActivityCornersRadius, 8388659, letterboxBackgroundColor);
        this.rightTopRoundedCorner = applyCornerAttrs(viewInflate.findViewById(R.id.roundedCornerTopRight), RoundedCornersDrawableFactory.Position.TOP_RIGHT, letterboxActivityCornersRadius, 8388661, letterboxBackgroundColor);
        this.leftBottomRoundedCorner = applyCornerAttrs(viewInflate.findViewById(R.id.roundedCornerBottomLeft), RoundedCornersDrawableFactory.Position.BOTTOM_LEFT, letterboxActivityCornersRadius, 8388691, letterboxBackgroundColor);
        this.rightBottomRoundedCorner = applyCornerAttrs(viewInflate.findViewById(R.id.roundedCornerBottomRight), RoundedCornersDrawableFactory.Position.BOTTOM_RIGHT, letterboxActivityCornersRadius, 8388693, letterboxBackgroundColor);
        return viewInflate;
    }

    private final void initSurface(final SurfaceControl surfaceControl) {
        this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersSurface.initSurface.1
            @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
            public final void runWithTransaction(SurfaceControl.Transaction transaction) {
                SurfaceControl surfaceControl2 = surfaceControl;
                if (surfaceControl2 != null) {
                    if (!surfaceControl2.isValid()) {
                        surfaceControl2 = null;
                    }
                    if (surfaceControl2 == null) {
                        return;
                    }
                    transaction.setLayer(surfaceControl2, 2000);
                }
            }
        });
    }

    public static /* synthetic */ void setCornersVisibility$default(RoundedCornersSurface roundedCornersSurface, ShellExecutor shellExecutor, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        roundedCornersSurface.setCornersVisibility(shellExecutor, z, z2);
    }

    public final SurfaceControl getLeash() {
        return this.leash;
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = this.surfaceBuilderSupplier.get().setContainerLayer().setName("LetterboxRoundedCornersParentSurface").setHidden(false).setParent(this.parentSurface).setCallsite("RoundedCornersSurface#attachToParentSurface").build();
        initSurface(surfaceControlBuild);
        this.leash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public final void release() {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.viewHost = null;
        }
        final SurfaceControl surfaceControl = this.leash;
        if (surfaceControl != null) {
            this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersSurface$release$2$1
                @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
                public final void runWithTransaction(SurfaceControl.Transaction transaction) {
                    transaction.remove(surfaceControl);
                }
            });
            this.leash = null;
        }
    }

    public final void setCornersVisibility(ShellExecutor shellExecutor, boolean z, boolean z2) {
        View view = this.leftTopRoundedCorner;
        if (view != null) {
            setCornersVisibility(view, shellExecutor, z, z2);
        }
        View view2 = this.rightTopRoundedCorner;
        if (view2 != null) {
            setCornersVisibility(view2, shellExecutor, z, z2);
        }
        View view3 = this.leftBottomRoundedCorner;
        if (view3 != null) {
            setCornersVisibility(view3, shellExecutor, z, z2);
        }
        View view4 = this.rightBottomRoundedCorner;
        if (view4 != null) {
            setCornersVisibility(view4, shellExecutor, z, z2);
        }
    }

    public final void setLeash(SurfaceControl surfaceControl) {
        this.leash = surfaceControl;
    }

    public final void updatePosition(SurfaceControl.Transaction transaction, int i, int i2) {
        SurfaceControl surfaceControl = this.leash;
        if (surfaceControl != null) {
            if (!surfaceControl.isValid()) {
                surfaceControl = null;
            }
            if (surfaceControl != null) {
                transaction.setPosition(surfaceControl, i, i2);
            }
        }
    }

    public final void updateSurfaceBounds(final Rect rect) {
        if (this.leash == null) {
            return;
        }
        this.letterboxBounds.set(rect);
        this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersSurface.updateSurfaceBounds.1
            @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
            public final void runWithTransaction(SurfaceControl.Transaction transaction) {
                SurfaceControl leash = RoundedCornersSurface.this.getLeash();
                if (leash != null) {
                    if (!leash.isValid()) {
                        leash = null;
                    }
                    if (leash == null) {
                        return;
                    }
                    Rect rect2 = rect;
                    transaction.setPosition(leash, rect2.left, rect2.top).setWindowCrop(leash, rect.width(), rect.height());
                }
            }
        });
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.relayout(getRoundedCornersViewWindowLayoutParams());
        }
    }

    public static /* synthetic */ void setCornersVisibility$default(RoundedCornersSurface roundedCornersSurface, View view, ShellExecutor shellExecutor, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        roundedCornersSurface.setCornersVisibility(view, shellExecutor, z, z2);
    }

    private final void setCornersVisibility(View view, ShellExecutor shellExecutor, boolean z, boolean z2) {
        Drawable background = view.getBackground();
        LetterboxRoundedCornersDrawable letterboxRoundedCornersDrawable = background instanceof LetterboxRoundedCornersDrawable ? (LetterboxRoundedCornersDrawable) background : null;
        if (letterboxRoundedCornersDrawable != null) {
            if (z) {
                letterboxRoundedCornersDrawable.show(shellExecutor, z2);
            } else {
                letterboxRoundedCornersDrawable.hide(shellExecutor, z2);
            }
        }
    }
}
