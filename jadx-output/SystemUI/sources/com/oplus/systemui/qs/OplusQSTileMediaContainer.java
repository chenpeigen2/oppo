package com.oplus.systemui.qs;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.qs.deprecated.QSPanelControllerBase;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.utils.SpringOverScroller;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSTileMediaContainer extends ConstraintLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSTileMediaContainer";
    public boolean isLargeFoldWithOpened;
    private ViewController.OnConfigurationChangedListener mConfigurationListener;
    public boolean mExpanded;
    private LinearLayout mFirstTileContainer;
    private final ArrayList<QSPanelControllerBase.TileRecord> mHlTiles;
    public boolean mIsMediaMode;
    public boolean mListening;
    private LinearLayout mQsMediaPanelContainer;
    private ConstraintLayout mQsSeekBarContainer;
    private LinearLayout mSecondTileContainer;
    private final ConstraintSet mTmpConstraintSet;
    private SpringOverScroller springOverScroller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQSTileMediaContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpConstraintSet = new ConstraintSet();
        this.mHlTiles = new ArrayList<>();
    }

    public final void addTileView(QSPanelControllerBase.TileRecord tileRecord) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "addHighlightTileView tileRecord=" + tileRecord + " mListening=" + this.mListening + " mExpanded=" + this.mExpanded, null, 8);
        this.mHlTiles.add(tileRecord);
        QSTile qSTile = tileRecord.tile;
        QSTileView qSTileView = tileRecord.tileView;
        qSTile.setListening(this, this.mListening);
        if (this.mHlTiles.size() > 1) {
            LinearLayout linearLayout = this.mSecondTileContainer;
            if (linearLayout != null) {
                linearLayout.addView(qSTileView);
            }
        } else {
            LinearLayout linearLayout2 = this.mFirstTileContainer;
            if (linearLayout2 != null) {
                linearLayout2.addView(qSTileView);
            }
        }
        ((OplusQSHighlightTileView) qSTileView).setCollapsedView(this.mExpanded);
    }

    @Override // android.view.View
    public final void computeScroll() {
        QSFragmentHelper.getInstance().computeScroll(this, this.springOverScroller);
    }

    public final View getAnimatorView() {
        return this.mFirstTileContainer;
    }

    public final boolean getMediaMode() {
        return this.mIsMediaMode;
    }

    public final SpringOverScroller getSpringOverScroller() {
        return this.springOverScroller;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        Trace.traceBegin(8L, "OplusQSTileMediaContainer-onConfigurationChanged");
        super.onConfigurationChanged(configuration);
        updateResources$3();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onConfigurationChanged: expand: " + this.mExpanded + ", newConfig: " + configuration, null, 8);
        ViewController.OnConfigurationChangedListener onConfigurationChangedListener = this.mConfigurationListener;
        if (onConfigurationChangedListener != null) {
            onConfigurationChangedListener.onConfigurationChange(configuration);
        }
        Trace.traceEnd(8L);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mFirstTileContainer = (LinearLayout) findViewById(R.id.hl_tile_one_holder);
        this.mSecondTileContainer = (LinearLayout) findViewById(R.id.hl_tile_two_holder);
        this.mQsMediaPanelContainer = (LinearLayout) findViewById(R.id.media_container);
        this.mQsSeekBarContainer = (ConstraintLayout) findViewById(R.id.seekbar_container);
        this.springOverScroller = new SpringOverScroller(((ViewGroup) this).mContext);
    }

    public final void removeTiles() {
        ArrayList<QSPanelControllerBase.TileRecord> arrayList;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "removeTiles", null, 8);
        int size = this.mHlTiles.size();
        int i = 0;
        while (true) {
            arrayList = this.mHlTiles;
            if (i >= size) {
                break;
            }
            arrayList.get(i).tile.setListening(this, false);
            i++;
        }
        arrayList.clear();
        LinearLayout linearLayout = this.mSecondTileContainer;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = this.mFirstTileContainer;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
    }

    public final void setConfigurationChangeListener(ViewController.OnConfigurationChangedListener onConfigurationChangedListener) {
        this.mConfigurationListener = onConfigurationChangedListener;
    }

    public final void setExpanded(boolean z) {
        if (this.mExpanded != z) {
            this.mExpanded = z;
            int size = this.mHlTiles.size();
            for (int i = 0; i < size; i++) {
                ((OplusQSHighlightTileView) this.mHlTiles.get(i).tileView).setCollapsedView(this.mExpanded);
            }
        }
    }

    public final void setExpansion(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        int size = this.mHlTiles.size();
        for (int i = 0; i < size; i++) {
            ((OplusQSHighlightTileView) this.mHlTiles.get(i).tileView).setExpandFraction(f);
        }
    }

    public final void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setListening: listening=", "OplusQSTileMediaContainer-->", "SystemUi--QuickSettings", z);
        }
        this.mListening = z;
        int size = this.mHlTiles.size();
        for (int i = 0; i < size; i++) {
            this.mHlTiles.get(i).tile.setListening(this, z);
            this.mHlTiles.get(i).tileView.setListening(z);
        }
    }

    public final void setMediaMode(boolean z) throws Resources.NotFoundException {
        OplusNotificationLogger.logMediaPanel(TAG, "setMediaMode: isMediaMode=" + z + ";old=" + this.mIsMediaMode);
        this.mIsMediaMode = z;
        updateResources$3();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x044f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateResources$3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSTileMediaContainer.updateResources$3():void");
    }

    public final float updateSubTranslationY(float f, int i, Function1 function1, boolean z) {
        if (z) {
            LinearLayout linearLayout = this.mFirstTileContainer;
            if (linearLayout != null) {
                linearLayout.setTranslationY(0.0f);
            }
            LinearLayout linearLayout2 = this.mSecondTileContainer;
            if (linearLayout2 != null) {
                linearLayout2.setTranslationY(0.0f);
            }
        } else {
            LinearLayout linearLayout3 = this.mQsMediaPanelContainer;
            if (linearLayout3 != null && linearLayout3.getVisibility() == 0) {
                Float fValueOf = function1 != null ? Float.valueOf(((Number) function1.invoke(Integer.valueOf(i + 1))).floatValue()) : null;
                LinearLayout linearLayout4 = this.mFirstTileContainer;
                if (linearLayout4 != null) {
                    linearLayout4.setTranslationY(fValueOf != null ? fValueOf.floatValue() : 0.0f);
                }
                LinearLayout linearLayout5 = this.mSecondTileContainer;
                if (linearLayout5 != null) {
                    linearLayout5.setTranslationY(fValueOf != null ? fValueOf.floatValue() : 0.0f);
                }
                if (fValueOf != null) {
                    return fValueOf.floatValue();
                }
            }
        }
        return 0.0f;
    }

    public final void updateTileColor() {
        int size = this.mHlTiles.size();
        for (int i = 0; i < size; i++) {
            QSPanelControllerBase.TileRecord tileRecord = this.mHlTiles.get(i);
            OplusQSHighlightTileView oplusQSHighlightTileView = (OplusQSHighlightTileView) tileRecord.tileView;
            QSTile qSTile = tileRecord.tile;
            oplusQSHighlightTileView.onQsColorStateChanged(qSTile != null ? qSTile.getState() : null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateViewState(float r4, float r5) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSTileMediaContainer.updateViewState(float, float):void");
    }
}
