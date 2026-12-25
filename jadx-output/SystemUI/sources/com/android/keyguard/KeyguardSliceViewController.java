package com.android.keyguard;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.View;
import androidx.collection.ArraySet;
import androidx.lifecycle.Observer;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.widget.ListContent;
import androidx.slice.widget.RowContent;
import androidx.slice.widget.SliceLiveData;
import com.android.keyguard.KeyguardSliceView;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class KeyguardSliceViewController extends ViewController implements Dumpable {
    public final ActivityStarter mActivityStarter;
    public final Handler mBgHandler;
    public Map mClickActions;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public int mDisplayId;
    public final DisplayTracker mDisplayTracker;
    public final DumpManager mDumpManager;
    public final Handler mHandler;
    public Uri mKeyguardSliceUri;
    public SliceLiveData.SliceLiveDataImpl mLiveData;
    public final AnonymousClass2 mObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSliceViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardSliceViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            ((KeyguardSliceView) this.this$0.mView).onDensityOrFontScaleChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            KeyguardSliceView keyguardSliceView = (KeyguardSliceView) this.this$0.mView;
            for (int i = 0; i < keyguardSliceView.mRow.getChildCount(); i++) {
                View childAt = keyguardSliceView.mRow.getChildAt(i);
                if (childAt instanceof KeyguardSliceView.KeyguardSliceTextView) {
                    ((KeyguardSliceView.KeyguardSliceTextView) childAt).setTextAppearance(R.style.TextAppearance_Keyguard_Secondary);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSliceViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements Observer {
        public /* synthetic */ KeyguardSliceViewController this$0;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            Slice slice = (Slice) obj;
            KeyguardSliceViewController keyguardSliceViewController = this.this$0;
            Trace.beginSection("KeyguardSliceViewController#showSlice");
            boolean z = false;
            if (slice == null) {
                KeyguardSliceView keyguardSliceView = (KeyguardSliceView) keyguardSliceViewController.mView;
                keyguardSliceView.mTitle.setVisibility(8);
                keyguardSliceView.mRow.setVisibility(8);
                keyguardSliceView.mHasHeader = false;
                Runnable runnable = keyguardSliceView.mContentChangeListener;
                if (runnable != null) {
                    runnable.run();
                }
                Trace.endSection();
                return;
            }
            ListContent listContent = new ListContent(slice);
            RowContent header = listContent.getHeader();
            if (header != null && !ArrayUtils.contains(header.getSliceItem().mHints, "list_item")) {
                z = true;
            }
            List list = (List) listContent.getRowItems().stream().filter(new KeyguardSliceViewController$$ExternalSyntheticLambda2()).collect(Collectors.toList());
            KeyguardSliceView keyguardSliceView2 = (KeyguardSliceView) keyguardSliceViewController.mView;
            if (!z) {
                header = null;
            }
            keyguardSliceViewController.mClickActions = keyguardSliceView2.showSlice(header, list);
            Trace.endSection();
        }
    }

    public KeyguardSliceViewController(Handler handler, Handler handler2, KeyguardSliceView keyguardSliceView, ActivityStarter activityStarter, ConfigurationController configurationController, DumpManager dumpManager, DisplayTracker displayTracker) {
        super(keyguardSliceView);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mObserver = anonymousClass2;
        this.mHandler = handler;
        this.mBgHandler = handler2;
        this.mActivityStarter = activityStarter;
        this.mConfigurationController = configurationController;
        this.mDumpManager = dumpManager;
        this.mDisplayTracker = displayTracker;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("  mClickActions: " + this.mClickActions);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl;
        Display display = ((KeyguardSliceView) this.mView).getDisplay();
        if (display != null) {
            this.mDisplayId = display.getDisplayId();
        }
        if (this.mDisplayId == this.mDisplayTracker.getDefaultDisplayId() && (sliceLiveDataImpl = this.mLiveData) != null) {
            sliceLiveDataImpl.observeForever(this.mObserver);
        }
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mDumpManager.registerNormalDumpable("KeyguardSliceViewCtrl@" + Integer.toHexString(hashCode()), this);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl;
        if (this.mDisplayId == this.mDisplayTracker.getDefaultDisplayId() && (sliceLiveDataImpl = this.mLiveData) != null) {
            sliceLiveDataImpl.removeObserver(this.mObserver);
        }
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mDumpManager.unregisterDumpable("KeyguardSliceViewCtrl@" + Integer.toHexString(hashCode()));
    }

    public void setupUri(String str) {
        boolean z;
        if (str == null) {
            str = KeyguardSliceProvider.KEYGUARD_SLICE_URI;
        }
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl = this.mLiveData;
        AnonymousClass2 anonymousClass2 = this.mObserver;
        if (sliceLiveDataImpl == null || sliceLiveDataImpl.mActiveCount <= 0) {
            z = false;
        } else {
            sliceLiveDataImpl.removeObserver(anonymousClass2);
            z = true;
        }
        this.mKeyguardSliceUri = Uri.parse(str);
        Context context = ((KeyguardSliceView) this.mView).getContext();
        Uri uri = this.mKeyguardSliceUri;
        ArraySet arraySet = SliceLiveData.SUPPORTED_SPECS;
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl2 = new SliceLiveData.SliceLiveDataImpl(context.getApplicationContext(), uri, null);
        this.mLiveData = sliceLiveDataImpl2;
        if (z) {
            sliceLiveDataImpl2.observeForever(anonymousClass2);
        }
    }
}
