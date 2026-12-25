package ir.armaturban.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.TextUtils;
import java.util.*;

public class MainActivity extends Activity {
    LinearLayout root, body;
    final int ink=Color.rgb(27,45,57), teal=Color.rgb(0,125,120), pale=Color.rgb(241,246,245);
    final String[] topics={
        "اصول کلی آرماتوربندی|آرماتورها باید مطابق نقشه‌های مصوب، مشخصات فنی پروژه و ضوابط مبحث نهم انتخاب، برش و نصب شوند. پیش از اجرا، آخرین نقشه‌ها و اصلاحیه‌ها را کنترل کنید.",
        "آرماتورهای طولی ستون|تعداد، قطر، آرایش و محل وصله میلگردهای طولی ستون تابع نقشه سازه و ضوابط لرزه‌ای طرح است. تداوم میلگردها، مهار مناسب و جلوگیری از جابه‌جایی قفسه هنگام بتن‌ریزی را کنترل کنید.",
        "خاموت و سنجاقی ستون|خاموت‌ها وظیفه محصورشدگی و مهار جانبی میلگردهای طولی را دارند. قطر، فاصله، شکل قلاب و ناحیه‌بندی باید از نقشه و ضوابط مربوط به سیستم سازه‌ای استخراج شود.",
        "تیرها و نواحی اتصال|میلگردهای بالا و پایین، تقویتی، برشی و مهاری باید با جزئیات نقشه تطبیق داده شوند. تراکم آرماتور در گره تیر و ستون و امکان عبور بتن و ویبراتور اهمیت دارد.",
        "دال و سقف|قطر، فاصله، جهت و محل میلگردهای اصلی و حرارتی/توزیعی را با نقشه کنترل کنید. پوشش بتن، لقمه‌ها، خرک‌ها و تثبیت شبکه فوقانی پیش از بتن‌ریزی بررسی شود.",
        "فونداسیون|محل شبکه‌های بالا و پایین، آرماتورهای انتظار، طول مهاری، وصله‌ها و پوشش بتن باید مطابق نقشه اجرایی و شرایط تماس با خاک کنترل شود.",
        "وصله پوششی و طول مهاری|طول و محل وصله یا مهاری عدد ثابتی برای همه شرایط نیست؛ به قطر و نوع میلگرد، مقاومت مصالح، وضعیت چسبندگی، تنش، محصورشدگی و ضوابط لرزه‌ای وابسته است. مقدار نهایی را از نقشه و محاسبات مصوب بگیرید.",
        "پوشش بتن و فاصله آزاد|پوشش بتن برای دوام و حفاظت آرماتور ضروری است. مقدار لازم به شرایط محیطی، نوع عضو، تماس با خاک/هوا و الزامات حریق وابسته است؛ از روی حدس یا یک عدد عمومی اجرا نکنید."
    };
    String[] checks={"آخرین نسخه نقشه‌های سازه و جزئیات اجرایی در کارگاه موجود است","قطر، تعداد و فاصله میلگردها با نقشه تطبیق داده شده","محل و طول وصله‌ها و مهاری‌ها مطابق نقشه کنترل شده","خاموت‌ها، قلاب‌ها و سنجاقی‌ها درست نصب شده‌اند","پوشش بتن و لقمه‌های مناسب کنترل شده‌اند","شبکه‌ها و قفسه‌ها با اسپیسر/خرک تثبیت شده‌اند","میلگردها عاری از گل، روغن و آلودگی مؤثر هستند","بازشوها، غلاف‌ها و قطعات مدفون کنترل شده‌اند","امکان عبور بتن و ویبراتور بررسی شده است","تأیید ناظر/دستگاه نظارت پیش از بتن‌ریزی اخذ شده است"};
    @Override public void onCreate(Bundle b){super.onCreate(b); showHome();}
    TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.RIGHT);t.setTypeface(null,bold?Typeface.BOLD:Typeface.NORMAL);t.setPadding(4,6,4,6);return t;}
    void base(String title){root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(pale);root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);setContentView(root);
        TextView bar=text("آرماتوربان  |  "+title,20,Color.WHITE,true);bar.setBackgroundColor(ink);bar.setPadding(18,18,18,18);root.addView(bar);
        HorizontalScrollView nav=new HorizontalScrollView(this);LinearLayout n=new LinearLayout(this);n.setPadding(6,5,6,5);n.setBackgroundColor(Color.WHITE);
        String[] labels={"خانه","آموزش","چک‌لیست","محاسبه‌گر"};
        for(String s:labels){Button x=new Button(this);x.setText(s);x.setTextSize(12);x.setOnClickListener(v->{if(s.equals("خانه"))showHome();else if(s.equals("آموزش"))showTopics();else if(s.equals("چک‌لیست"))showChecklist();else showCalculator();});n.addView(x);}
        nav.addView(n);root.addView(nav);
        ScrollView sc=new ScrollView(this);body=new LinearLayout(this);body.setOrientation(1);body.setPadding(14,12,14,24);sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
    }
    void card(String title,String desc,Runnable action){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(14,12,14,12);c.setBackgroundColor(Color.WHITE);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,0,0,10);body.addView(c,p);c.addView(text(title,17,ink,true));c.addView(text(desc,14,Color.DKGRAY,false));if(action!=null){Button b=new Button(this);b.setText("مشاهده");b.setOnClickListener(v->action.run());c.addView(b);}}
    void showHome(){base("راهنمای کارگاهی");card("آموزش مبحث نهم","مرور موضوعی نکات آرماتوربندی در ستون، تیر، دال و فونداسیون.",()->showTopics());card("چک‌لیست پیش از بتن‌ریزی","موارد مهم کنترل آرماتورها را در کارگاه علامت بزنید.",()->showChecklist());card("محاسبه وزن میلگرد","برآورد وزن تقریبی میلگرد بر اساس قطر و طول.",()->showCalculator());card("یادآوری مهم","این برنامه ابزار آموزشی و کنترل اولیه است؛ جایگزین نقشه مصوب، محاسبات طراح، متن رسمی مقررات ملی و تأیید مهندس ناظر نیست.",null);}
    void showTopics(){base("آموزش");EditText search=new EditText(this);search.setSingleLine(true);search.setHint("جست‌وجو در موضوعات...");body.addView(search);LinearLayout list=new LinearLayout(this);list.setOrientation(1);body.addView(list);Runnable render=()->{list.removeAllViews();String q=search.getText().toString().trim();for(String item:topics){String[] a=item.split("\\|",2);if(q.isEmpty()||item.contains(q)){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(12,10,12,10);c.setBackgroundColor(Color.WHITE);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,0,0,8);list.addView(c,p);TextView h=text(a[0],16,teal,true);c.addView(h);TextView d=text(a[1],13,ink,false);d.setMaxLines(3);d.setEllipsize(TextUtils.TruncateAt.END);c.addView(d);Button b=new Button(this);b.setText("مطالعه کامل");b.setOnClickListener(v->showTopic(a[0],a[1]));c.addView(b);}}};search.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int count,int after){}public void onTextChanged(CharSequence s,int st,int before,int count){render.run();}public void afterTextChanged(android.text.Editable e){}});render.run();}
    void showTopic(String h,String d){base("مطالعه موضوع");card(h,d,null);card("در کارگاه کنترل کنید","نقشه آخرین ویرایش، مشخصات فنی پروژه، دستورکارهای تأییدشده و نظر دستگاه نظارت را ملاک قرار دهید.",null);Button b=new Button(this);b.setText("بازگشت به آموزش");b.setOnClickListener(v->showTopics());body.addView(b);}
    void showChecklist(){base("چک‌لیست بتن‌ریزی");TextView info=text("موارد انجام‌شده را علامت بزنید. این فهرست عمومی است و باید با چک‌لیست مصوب پروژه تطبیق داده شود.",13,ink,false);body.addView(info);final TextView count=text("۰ از "+checks.length+" مورد",15,teal,true);body.addView(count);LinearLayout items=new LinearLayout(this);items.setOrientation(1);body.addView(items);for(String s:checks){CheckBox cb=new CheckBox(this);cb.setText(s);cb.setTextSize(14);cb.setPadding(4,8,4,8);items.addView(cb);cb.setOnCheckedChangeListener((v,on)->{int n=0;for(int i=0;i<items.getChildCount();i++)if(((CheckBox)items.getChildAt(i)).isChecked())n++;count.setText(n+" از "+checks.length+" مورد");});}Button reset=new Button(this);reset.setText("پاک کردن علامت‌ها");reset.setOnClickListener(v->{for(int i=0;i<items.getChildCount();i++)((CheckBox)items.getChildAt(i)).setChecked(false);});body.addView(reset);}
    void showCalculator(){base("محاسبه وزن");card("فرمول تقریبی وزن واحد طول","وزن هر متر میلگرد (کیلوگرم) ≈ قطر به توان ۲ ÷ ۱۶۲. این رابطه برای برآورد سریع است؛ وزن نهایی را با جدول/گواهی محصول کنترل کنید.",null);
        EditText dia=new EditText(this);dia.setHint("قطر میلگرد (میلی‌متر)");dia.setInputType(2);body.addView(dia);EditText len=new EditText(this);len.setHint("طول کل (متر)");len.setInputType(8194);body.addView(len);EditText qty=new EditText(this);qty.setHint("تعداد شاخه/قطعه (اختیاری؛ پیش‌فرض ۱)");qty.setInputType(2);body.addView(qty);Button calc=new Button(this);calc.setText("محاسبه وزن تقریبی");body.addView(calc);TextView out=text("",18,teal,true);body.addView(out);calc.setOnClickListener(v->{try{double d=Double.parseDouble(dia.getText().toString()),l=Double.parseDouble(len.getText().toString());String qs=qty.getText().toString().trim();double n=qs.isEmpty()?1:Double.parseDouble(qs);if(d<=0||l<=0||n<=0)throw new Exception();double unit=d*d/162.0,total=unit*l*n;out.setText(String.format(Locale.US,"وزن واحد طول: %.3f کیلوگرم/متر\\nوزن کل تقریبی: %.2f کیلوگرم",unit,total));}catch(Exception e){out.setText("لطفاً قطر، طول و تعداد معتبر وارد کنید.");}});}
}
