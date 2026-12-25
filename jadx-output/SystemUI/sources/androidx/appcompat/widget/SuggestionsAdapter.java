package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import com.android.systemui.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mCommitIconResId;
    public int mFlagsCol;
    public int mIconName1Col;
    public int mIconName2Col;
    public WeakHashMap mOutsideDrawablesCache;
    public Context mProviderContext;
    public int mQueryRefinement;
    public SearchView mSearchView;
    public SearchableInfo mSearchable;
    public int mText1Col;
    public int mText2Col;
    public int mText2UrlCol;
    public ColorStateList mUrlColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChildViewCache {
        public ImageView mIcon1;
        public ImageView mIcon2;
        public ImageView mIconRefine;
        public TextView mText1;
        public TextView mText2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.drawable.Drawable getDefaultIcon1() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r8 = this;
            android.app.SearchableInfo r0 = r8.mSearchable
            android.content.ComponentName r0 = r0.getSearchActivity()
            java.lang.String r1 = r0.flattenToShortString()
            java.util.WeakHashMap r2 = r8.mOutsideDrawablesCache
            boolean r2 = r2.containsKey(r1)
            r3 = 0
            if (r2 == 0) goto L29
            java.util.WeakHashMap r0 = r8.mOutsideDrawablesCache
            java.lang.Object r0 = r0.get(r1)
            android.graphics.drawable.Drawable$ConstantState r0 = (android.graphics.drawable.Drawable.ConstantState) r0
            if (r0 != 0) goto L1e
            goto L78
        L1e:
            android.content.Context r1 = r8.mProviderContext
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.drawable.Drawable r3 = r0.newDrawable(r1)
            goto L78
        L29:
            java.lang.String r2 = "SuggestionsAdapter"
            android.content.Context r4 = r8.mProviderContext
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            r5 = 128(0x80, float:1.8E-43)
            android.content.pm.ActivityInfo r5 = r4.getActivityInfo(r0, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L62
            int r6 = r5.getIconResource()
            if (r6 != 0) goto L3f
        L3d:
            r4 = r3
            goto L6b
        L3f:
            java.lang.String r7 = r0.getPackageName()
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r7, r6, r5)
            if (r4 != 0) goto L6b
            java.lang.String r4 = "Invalid icon resource "
            java.lang.String r5 = " for "
            java.lang.StringBuilder r4 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r6, r4, r5)
            java.lang.String r0 = r0.flattenToShortString()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            android.util.Log.w(r2, r0)
            goto L3d
        L62:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r2, r0)
            goto L3d
        L6b:
            if (r4 != 0) goto L6e
            goto L72
        L6e:
            android.graphics.drawable.Drawable$ConstantState r3 = r4.getConstantState()
        L72:
            java.util.WeakHashMap r0 = r8.mOutsideDrawablesCache
            r0.put(r1, r3)
            r3 = r4
        L78:
            if (r3 == 0) goto L7b
            return r3
        L7b:
            android.content.Context r8 = r8.mProviderContext
            android.content.pm.PackageManager r8 = r8.getPackageManager()
            android.graphics.drawable.Drawable r8 = r8.getDefaultActivityIcon()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SuggestionsAdapter.getDefaultIcon1():android.graphics.drawable.Drawable");
    }

    public static String getStringOrNull(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final void bindView(View view, Cursor cursor) throws PackageManager.NameNotFoundException, NumberFormatException, IOException {
        Drawable drawableFromResourceValue;
        String stringOrNull;
        ChildViewCache childViewCache = (ChildViewCache) view.getTag();
        int i = this.mFlagsCol;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (childViewCache.mText1 != null) {
            String stringOrNull2 = getStringOrNull(cursor, this.mText1Col);
            TextView textView = childViewCache.mText1;
            textView.setText(stringOrNull2);
            if (TextUtils.isEmpty(stringOrNull2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        if (childViewCache.mText2 != null) {
            String stringOrNull3 = getStringOrNull(cursor, this.mText2UrlCol);
            if (stringOrNull3 != null) {
                if (this.mUrlColor == null) {
                    TypedValue typedValue = new TypedValue();
                    this.mProviderContext.getTheme().resolveAttribute(R.attr.textColorSearchUrl, typedValue, true);
                    this.mUrlColor = this.mProviderContext.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(stringOrNull3);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.mUrlColor, null), 0, stringOrNull3.length(), 33);
                stringOrNull = spannableString;
            } else {
                stringOrNull = getStringOrNull(cursor, this.mText2Col);
            }
            boolean zIsEmpty = TextUtils.isEmpty(stringOrNull);
            TextView textView2 = childViewCache.mText1;
            if (zIsEmpty) {
                if (textView2 != null) {
                    textView2.setSingleLine(false);
                    childViewCache.mText1.setMaxLines(2);
                }
            } else if (textView2 != null) {
                textView2.setSingleLine(true);
                childViewCache.mText1.setMaxLines(1);
            }
            TextView textView3 = childViewCache.mText2;
            textView3.setText(stringOrNull);
            if (TextUtils.isEmpty(stringOrNull)) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
            }
        }
        ImageView imageView = childViewCache.mIcon1;
        if (imageView != null) {
            int i3 = this.mIconName1Col;
            if (i3 == -1) {
                drawableFromResourceValue = null;
            } else {
                drawableFromResourceValue = getDrawableFromResourceValue(cursor.getString(i3));
                if (drawableFromResourceValue == null) {
                    drawableFromResourceValue = getDefaultIcon1();
                }
            }
            imageView.setImageDrawable(drawableFromResourceValue);
            if (drawableFromResourceValue == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableFromResourceValue.setVisible(false, false);
                drawableFromResourceValue.setVisible(true, false);
            }
        }
        ImageView imageView2 = childViewCache.mIcon2;
        if (imageView2 != null) {
            int i4 = this.mIconName2Col;
            Drawable drawableFromResourceValue2 = i4 != -1 ? getDrawableFromResourceValue(cursor.getString(i4)) : null;
            imageView2.setImageDrawable(drawableFromResourceValue2);
            if (drawableFromResourceValue2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableFromResourceValue2.setVisible(false, false);
                drawableFromResourceValue2.setVisible(true, false);
            }
        }
        int i5 = this.mQueryRefinement;
        if (i5 != 2 && (i5 != 1 || (i2 & 1) == 0)) {
            childViewCache.mIconRefine.setVisibility(8);
            return;
        }
        childViewCache.mIconRefine.setVisibility(0);
        childViewCache.mIconRefine.setTag(childViewCache.mText1.getText());
        childViewCache.mIconRefine.setOnClickListener(this);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final void changeCursor(Cursor cursor) {
        try {
            super.changeCursor(cursor);
            if (cursor != null) {
                this.mText1Col = cursor.getColumnIndex("suggest_text_1");
                this.mText2Col = cursor.getColumnIndex("suggest_text_2");
                this.mText2UrlCol = cursor.getColumnIndex("suggest_text_2_url");
                this.mIconName1Col = cursor.getColumnIndex("suggest_icon_1");
                this.mIconName2Col = cursor.getColumnIndex("suggest_icon_2");
                this.mFlagsCol = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final CharSequence convertToString(Cursor cursor) {
        String stringOrNull;
        String stringOrNull2;
        if (cursor == null) {
            return null;
        }
        String stringOrNull3 = getStringOrNull(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (stringOrNull3 != null) {
            return stringOrNull3;
        }
        if (this.mSearchable.shouldRewriteQueryFromData() && (stringOrNull2 = getStringOrNull(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return stringOrNull2;
        }
        if (!this.mSearchable.shouldRewriteQueryFromText() || (stringOrNull = getStringOrNull(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return stringOrNull;
    }

    public final Drawable getDrawableFromResourceUri(Uri uri) throws PackageManager.NameNotFoundException, NumberFormatException, FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException(FileProvider$$ExternalSyntheticOutline0.m(uri, "No authority: "));
        }
        try {
            Resources resourcesForApplication = this.mProviderContext.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException(FileProvider$$ExternalSyntheticOutline0.m(uri, "No path: "));
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException(FileProvider$$ExternalSyntheticOutline0.m(uri, "Single path segment is not a resource ID: "));
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException(FileProvider$$ExternalSyntheticOutline0.m(uri, "More than two path segments: "));
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException(FileProvider$$ExternalSyntheticOutline0.m(uri, "No resource found for: "));
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException(FileProvider$$ExternalSyntheticOutline0.m(uri, "No package found for authority: "));
        }
    }

    public final Drawable getDrawableFromResourceValue(String str) throws PackageManager.NameNotFoundException, NumberFormatException, IOException {
        Drawable drawableFromResourceUri = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i = Integer.parseInt(str);
                String str2 = "android.resource://" + this.mProviderContext.getPackageName() + "/" + i;
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.mOutsideDrawablesCache.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawable = this.mProviderContext.getDrawable(i);
                if (drawable != null) {
                    this.mOutsideDrawablesCache.put(str2, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) this.mOutsideDrawablesCache.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableFromResourceUri = getDrawableFromResourceUri(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.mProviderContext.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
                            }
                            drawableFromResourceUri = drawableCreateFromStream;
                        } finally {
                        }
                    }
                } catch (FileNotFoundException e2) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
                }
                if (drawableFromResourceUri != null) {
                    this.mOutsideDrawablesCache.put(str, drawableFromResourceUri.getConstantState());
                }
            }
        }
        return drawableFromResourceUri;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            this.getCursor();
            View viewInflate = this.mInflater.inflate(this.mDropDownLayout, viewGroup, false);
            if (viewInflate != null) {
                ((ChildViewCache) viewInflate.getTag()).mText1.setText(e.toString());
            }
            return viewInflate;
        }
    }

    public int getQueryRefinement() {
        return this.mQueryRefinement;
    }

    public final Cursor getSearchManagerSuggestions(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.mProviderContext.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            this.getCursor();
            View viewNewView = this.newView(viewGroup);
            ((ChildViewCache) viewNewView.getTag()).mText1.setText(e.toString());
            return viewNewView;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final View newView(ViewGroup viewGroup) {
        View viewInflate = this.mInflater.inflate(this.mLayout, viewGroup, false);
        ChildViewCache childViewCache = new ChildViewCache();
        childViewCache.mText1 = (TextView) viewInflate.findViewById(android.R.id.text1);
        childViewCache.mText2 = (TextView) viewInflate.findViewById(android.R.id.text2);
        childViewCache.mIcon1 = (ImageView) viewInflate.findViewById(android.R.id.icon1);
        childViewCache.mIcon2 = (ImageView) viewInflate.findViewById(android.R.id.icon2);
        childViewCache.mIconRefine = (ImageView) viewInflate.findViewById(R.id.edit_query);
        VarHandle.storeStoreFence();
        viewInflate.setTag(childViewCache);
        ((ImageView) viewInflate.findViewById(R.id.edit_query)).setImageResource(this.mCommitIconResId);
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = getCursor();
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = getCursor();
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.mSearchView.onQueryRefine((CharSequence) tag);
        }
    }

    public void setQueryRefinement(int i) {
        this.mQueryRefinement = i;
    }
}
