package com.oplus.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusEditTextActivity extends AppCompatActivity implements ClipboardManager.OnPrimaryClipChangedListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusEditTextActivity";
    private final DialogInterface.OnClickListener dialogClickListener;
    public View dividerLine;
    private AppBarLayout.LayoutParams dividerParams;
    private CharSequence initialEditText;
    private Handler mBgHandler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
    private ClipboardManager mClipboardManager;
    public EditText mEditText;
    public boolean mSensitive;
    public int marginCommon;
    public int marginLeftRight;
    private AlertDialog quitEditDialog;
    private MenuItem saveItem;
    private final OplusEditTextActivity$scrollChangedListener$1 scrollChangedListener;
    public int slideAlphaOffset;
    public int slideWidthThreshold;
    private final TextWatcher textWatcher;
    public COUIToolbar toolbar;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusEditTextActivity() {
        OplusEditTextActivity$dialogClickListener$1 oplusEditTextActivity$dialogClickListener$1 = new OplusEditTextActivity$dialogClickListener$1();
        oplusEditTextActivity$dialogClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dialogClickListener = oplusEditTextActivity$dialogClickListener$1;
        OplusEditTextActivity$textWatcher$1 oplusEditTextActivity$textWatcher$1 = new OplusEditTextActivity$textWatcher$1();
        oplusEditTextActivity$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = oplusEditTextActivity$textWatcher$1;
        OplusEditTextActivity$scrollChangedListener$1 oplusEditTextActivity$scrollChangedListener$1 = new OplusEditTextActivity$scrollChangedListener$1();
        oplusEditTextActivity$scrollChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrollChangedListener = oplusEditTextActivity$scrollChangedListener$1;
    }

    public static final void access$dismissDialog(OplusEditTextActivity oplusEditTextActivity) {
        AlertDialog alertDialog = oplusEditTextActivity.quitEditDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        alertDialog.dismiss();
    }

    public static final void access$handleClipboardData(OplusEditTextActivity oplusEditTextActivity, boolean z, CharSequence charSequence) {
        ClipData clipDataNewPlainText = ClipData.newPlainText("text", charSequence);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", z);
        clipDataNewPlainText.getDescription().setExtras(persistableBundle);
        ClipboardManager clipboardManager = oplusEditTextActivity.mClipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        if (oplusEditTextActivity.isFinishing() || oplusEditTextActivity.isDestroyed()) {
            return;
        }
        oplusEditTextActivity.finish();
    }

    public static final void access$saveToClipboard(final OplusEditTextActivity oplusEditTextActivity) {
        InputMethodManager inputMethodManager = (InputMethodManager) oplusEditTextActivity.getSystemService(InputMethodManager.class);
        EditText editText = oplusEditTextActivity.mEditText;
        if (editText == null) {
            editText = null;
        }
        final Editable text = editText.getText();
        text.clearSpans();
        if (inputMethodManager != null) {
            EditText editText2 = oplusEditTextActivity.mEditText;
            IBinder windowToken = (editText2 != null ? editText2 : null).getWindowToken();
            final Handler handler = oplusEditTextActivity.mBgHandler;
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0, new ResultReceiver(handler) { // from class: com.oplus.systemui.clipboardoverlay.OplusEditTextActivity$saveToClipboard$1
                @Override // android.os.ResultReceiver
                public final void onReceiveResult(int i, Bundle bundle) {
                    OplusEditTextActivity oplusEditTextActivity2 = this.this$0;
                    OplusEditTextActivity.access$handleClipboardData(oplusEditTextActivity2, oplusEditTextActivity2.mSensitive, text);
                }
            });
            return;
        }
        Handler handler2 = oplusEditTextActivity.mBgHandler;
        OplusEditTextActivity$saveToClipboard$2$1 oplusEditTextActivity$saveToClipboard$2$1 = new OplusEditTextActivity$saveToClipboard$2$1();
        oplusEditTextActivity$saveToClipboard$2$1.this$0 = oplusEditTextActivity;
        oplusEditTextActivity$saveToClipboard$2$1.$editedText = text;
        VarHandle.storeStoreFence();
        handler2.post(oplusEditTextActivity$saveToClipboard$2$1);
    }

    public static final void access$showQuitEditDialog(OplusEditTextActivity oplusEditTextActivity) {
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(oplusEditTextActivity, R.style.COUIAlertDialog_Bottom).setTitle(R.string.clipboard_quit_editing_title);
        title.m8899setNeutralButton(R.string.clipboard_quit_edit, oplusEditTextActivity.dialogClickListener);
        title.m8897setNegativeButton(R.string.clipboard_continue_edit, oplusEditTextActivity.dialogClickListener);
        oplusEditTextActivity.quitEditDialog = title.show();
    }

    public static final void access$unSaveToClipboard(final OplusEditTextActivity oplusEditTextActivity) {
        InputMethodManager inputMethodManager = (InputMethodManager) oplusEditTextActivity.getSystemService(InputMethodManager.class);
        if (inputMethodManager == null) {
            Handler handler = oplusEditTextActivity.mBgHandler;
            OplusEditTextActivity$unSaveToClipboard$2$1 oplusEditTextActivity$unSaveToClipboard$2$1 = new OplusEditTextActivity$unSaveToClipboard$2$1();
            oplusEditTextActivity$unSaveToClipboard$2$1.this$0 = oplusEditTextActivity;
            VarHandle.storeStoreFence();
            handler.post(oplusEditTextActivity$unSaveToClipboard$2$1);
            return;
        }
        EditText editText = oplusEditTextActivity.mEditText;
        if (editText == null) {
            editText = null;
        }
        IBinder windowToken = editText.getWindowToken();
        final Handler handler2 = oplusEditTextActivity.mBgHandler;
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0, new ResultReceiver(handler2) { // from class: com.oplus.systemui.clipboardoverlay.OplusEditTextActivity$unSaveToClipboard$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                OplusEditTextActivity oplusEditTextActivity2 = this.this$0;
                OplusEditTextActivity.access$handleClipboardData(oplusEditTextActivity2, oplusEditTextActivity2.mSensitive, oplusEditTextActivity2.initialEditText);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.oplus_clipboard_edit_text_activity);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        this.toolbar = (COUIToolbar) requireViewById(R.id.toolbar);
        this.mEditText = (EditText) requireViewById(R.id.edit_text);
        COUIToolbar cOUIToolbar = this.toolbar;
        if (cOUIToolbar == null) {
            cOUIToolbar = null;
        }
        setSupportActionBar(cOUIToolbar);
        setTitle(R.string.clipboard_edit);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setHomeAsUpIndicator(R.drawable.coui_menu_ic_cancel_normal);
        }
        COUIToolbar cOUIToolbar2 = this.toolbar;
        if (cOUIToolbar2 == null) {
            cOUIToolbar2 = null;
        }
        OplusEditTextActivity$initToolbar$1 oplusEditTextActivity$initToolbar$1 = new OplusEditTextActivity$initToolbar$1();
        oplusEditTextActivity$initToolbar$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIToolbar2.setNavigationOnClickListener(oplusEditTextActivity$initToolbar$1);
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.setDisplayHomeAsUpEnabled(true);
        }
        COUIToolbar cOUIToolbar3 = this.toolbar;
        if (cOUIToolbar3 == null) {
            cOUIToolbar3 = null;
        }
        cOUIToolbar3.setTitle(getString(R.string.clipboard_edit));
        cOUIToolbar3.setIsTitleCenterStyle(false);
        View viewRequireViewById = requireViewById(R.id.divider_line);
        this.dividerLine = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
        this.dividerParams = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
        this.marginCommon = getResources().getDimensionPixelOffset(R.dimen.common_margin);
        this.slideWidthThreshold = getResources().getDimensionPixelOffset(R.dimen.divider_width_change_offset);
        this.slideAlphaOffset = getResources().getDimensionPixelOffset(R.dimen.line_alpha_range_change_offset);
        Object systemService = getSystemService(ClipboardManager.class);
        Objects.requireNonNull(systemService);
        this.mClipboardManager = (ClipboardManager) systemService;
        ScrollView scrollView = (ScrollView) findViewById(R.id.scroll_view);
        if (scrollView != null) {
            scrollView.setOnScrollChangeListener(this.scrollChangedListener);
        }
        getWindow().setNavigationBarContrastEnforced(false);
        getWindow().setDecorFitsSystemWindows(false);
        findViewById(R.id.editor_root).setOnApplyWindowInsetsListener(OplusEditTextActivity$setupWindowInsets$1.INSTANCE);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.edit_activity_menu, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_save);
        menuItemFindItem.setEnabled(false);
        OplusEditTextActivity$onCreateOptionsMenu$1$1 oplusEditTextActivity$onCreateOptionsMenu$1$1 = new OplusEditTextActivity$onCreateOptionsMenu$1$1();
        oplusEditTextActivity$onCreateOptionsMenu$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        menuItemFindItem.setOnMenuItemClickListener(oplusEditTextActivity$onCreateOptionsMenu$1$1);
        this.saveItem = menuItemFindItem;
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        ClipboardManager clipboardManager = this.mClipboardManager;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this);
        }
        super.onPause();
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public final void onPrimaryClipChanged() {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(InputMethodManager.class);
        if (inputMethodManager != null) {
            EditText editText = this.mEditText;
            if (editText == null) {
                editText = null;
            }
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() throws PackageManager.NameNotFoundException {
        super.onStart();
        ClipboardManager clipboardManager = this.mClipboardManager;
        ClipData primaryClip = clipboardManager != null ? clipboardManager.getPrimaryClip() : null;
        if (primaryClip == null) {
            finish();
            return;
        }
        PackageManager packageManager = getApplicationContext().getPackageManager();
        try {
            ClipboardManager clipboardManager2 = this.mClipboardManager;
            String primaryClipSource = clipboardManager2 != null ? clipboardManager2.getPrimaryClipSource() : null;
            if (primaryClipSource != null) {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(primaryClipSource, PackageManager.ApplicationInfoFlags.of(0L)));
                COUIToolbar cOUIToolbar = this.toolbar;
                if (cOUIToolbar == null) {
                    cOUIToolbar = null;
                }
                cOUIToolbar.setSubtitle(cOUIToolbar.getResources().getString(R.string.oplus_clipboard_edit_source, applicationLabel));
            }
        } catch (PackageManager.NameNotFoundException e) {
            ClipboardManager clipboardManager3 = this.mClipboardManager;
            Log.w(TAG, "Package not found: " + (clipboardManager3 != null ? clipboardManager3.getPrimaryClipSource() : null), e);
        }
        boolean z = false;
        CharSequence text = primaryClip.getItemAt(0).getText();
        this.initialEditText = text;
        EditText editText = this.mEditText;
        if (editText == null) {
            editText = null;
        }
        editText.setText(text);
        EditText editText2 = this.mEditText;
        if (editText2 == null) {
            editText2 = null;
        }
        editText2.requestFocus();
        EditText editText3 = this.mEditText;
        (editText3 != null ? editText3 : null).addTextChangedListener(this.textWatcher);
        if (primaryClip.getDescription().getExtras() != null && primaryClip.getDescription().getExtras().getBoolean("android.content.extra.IS_SENSITIVE")) {
            z = true;
        }
        this.mSensitive = z;
        ClipboardManager clipboardManager4 = this.mClipboardManager;
        if (clipboardManager4 != null) {
            clipboardManager4.addPrimaryClipChangedListener(this);
        }
    }
}
