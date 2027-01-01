import React from "react";
import { View, Text, ScrollView, Pressable } from "react-native";
import { useRouter } from "expo-router";
import { Ionicons } from "@expo/vector-icons";
import { colors } from "./theme";
import { Page, Content, Heading, Card, Label, Amount, SectionTitle } from "./components";

const recent = [
  { name: "Swiggy", category: "Food & Dining", date: "Today · 12:42 PM", amount: "−₹425", icon: "fast-food-outline" as const, tint: "#FFF1E8" },
  { name: "Salary", category: "Income", date: "Today · 9:15 AM", amount: "+₹85,000", icon: "wallet-outline" as const, tint: "#E8F8F1", positive: true },
  { name: "Uber", category: "Transport", date: "Yesterday · 8:30 PM", amount: "−₹189", icon: "car-outline" as const, tint: "#EDF3FA" },
  { name: "DMart", category: "Groceries", date: "30 Dec · 6:10 PM", amount: "−₹1,649", icon: "cart-outline" as const, tint: "#F0EDFA" },
];
const bars = [38, 58, 45, 72, 52, 88, 64];
export default function HomeScreen() {
  const router = useRouter();
  return <Page><ScrollView showsVerticalScrollIndicator={false}><Content wide>
    <Heading title="Good evening 👋" subtitle="Here’s your money overview for January 2027." right={<View style={{ backgroundColor: "#E8F8F5", borderRadius: 20, paddingHorizontal: 12, paddingVertical: 8, flexDirection: "row", gap: 6, alignItems: "center" }}><View style={{ width: 6, height: 6, borderRadius: 3, backgroundColor: colors.teal }} /><Text style={{ color: "#087F70", fontSize: 10, fontWeight: "800" }}>DEMO DATA</Text></View>} />
    <View style={{ flexDirection: "row", flexWrap: "wrap", gap: 14, marginBottom: 18 }}>
      <Card style={{ flex: 2, minWidth: 260, backgroundColor: colors.navy, borderColor: colors.navy, padding: 23 }}>
        <View style={{ flexDirection: "row", justifyContent: "space-between", alignItems: "center" }}><Text style={{ color: "#B6C4D8", fontSize: 12, fontWeight: "600" }}>Total balance</Text><Ionicons name="eye-outline" size={18} color="#B6C4D8" /></View>
        <Text style={{ color: "#FFFFFF", fontSize: 34, fontWeight: "800", letterSpacing: -1, marginTop: 10 }}>₹1,24,580.00</Text>
        <View style={{ flexDirection: "row", alignItems: "center", gap: 7, marginTop: 17 }}><View style={{ backgroundColor: "#244C50", paddingHorizontal: 8, paddingVertical: 5, borderRadius: 7 }}><Text style={{ color: "#6DE0C8", fontSize: 10, fontWeight: "800" }}>+8.4%</Text></View><Text style={{ color: "#A7B5C9", fontSize: 11 }}>compared with last month</Text></View>
      </Card>
      <Card style={{ flex: 1, minWidth: 190, justifyContent: "space-between" }}>
        <View style={{ flexDirection: "row", justifyContent: "space-between" }}><Label>Income this month</Label><Ionicons name="trending-up" color={colors.green} size={18} /></View>
        <Amount positive large>₹85,000</Amount><Text style={{ color: colors.muted, fontSize: 11 }}>Across 1 credit</Text>
      </Card>
      <Card style={{ flex: 1, minWidth: 190, justifyContent: "space-between" }}>
        <View style={{ flexDirection: "row", justifyContent: "space-between" }}><Label>Expenses this month</Label><Ionicons name="trending-down" color={colors.red} size={18} /></View>
        <Amount large>₹2,912</Amount><Text style={{ color: colors.muted, fontSize: 11 }}>Across 4 debits</Text>
      </Card>
    </View>
    <View style={{ flexDirection: "row", flexWrap: "wrap", gap: 16 }}>
      <Card style={{ flex: 1.5, minWidth: 280 }}>
        <SectionTitle title="Cash flow" action="This month" />
        <View style={{ flexDirection: "row", alignItems: "flex-end", height: 145, gap: 10, paddingTop: 12 }}>
          {bars.map((h, i) => <View key={i} style={{ flex: 1, alignItems: "center", justifyContent: "flex-end", height: "100%", gap: 7 }}><View style={{ width: "72%", height: `${h}%`, backgroundColor: i === 5 ? colors.teal : "#DCE9EF", borderRadius: 6 }} /><Text style={{ color: colors.muted, fontSize: 10 }}>{["M","T","W","T","F","S","S"][i]}</Text></View>)}
        </View>
        <View style={{ flexDirection: "row", gap: 18, marginTop: 15 }}><View style={{ flexDirection: "row", alignItems: "center", gap: 6 }}><View style={{ width: 7, height: 7, borderRadius: 4, backgroundColor: colors.teal }} /><Text style={{ color: colors.muted, fontSize: 10 }}>Income</Text></View><View style={{ flexDirection: "row", alignItems: "center", gap: 6 }}><View style={{ width: 7, height: 7, borderRadius: 4, backgroundColor: "#DCE9EF" }} /><Text style={{ color: colors.muted, fontSize: 10 }}>Expenses</Text></View></View>
      </Card>
      <Card style={{ flex: 1, minWidth: 260 }}>
        <SectionTitle title="Spending by category" action="View insights" />
        {[["Food & Dining","₹425",42,"#12B8A6"],["Groceries","₹1,649",76,"#6B8DB7"],["Transport","₹189",25,"#E6A45C"],["Entertainment","₹649",48,"#A38AD1"]].map(([name, amount, pct, color]: any) => <View key={name} style={{ marginTop: 13 }}><View style={{ flexDirection: "row", justifyContent: "space-between", marginBottom: 7 }}><Text style={{ color: colors.text, fontSize: 12, fontWeight: "600" }}>{name}</Text><Text style={{ color: colors.text, fontSize: 12, fontWeight: "700" }}>{amount}</Text></View><View style={{ height: 6, backgroundColor: "#EEF2F6", borderRadius: 8, overflow: "hidden" }}><View style={{ width: `${pct}%`, height: 6, borderRadius: 8, backgroundColor: color }} /></View></View>)}
      </Card>
    </View>
    <Card style={{ marginTop: 16 }}>
      <SectionTitle title="Recent activity" action="See all" />
      {recent.map((item, i) => <Pressable key={item.name} onPress={() => router.push("/transactions" as any)} style={{ flexDirection: "row", alignItems: "center", paddingVertical: 12, borderTopWidth: i === 0 ? 0 : 1, borderTopColor: colors.border, gap: 12 }}>
        <View style={{ width: 40, height: 40, borderRadius: 13, backgroundColor: item.tint, alignItems: "center", justifyContent: "center" }}><Ionicons name={item.icon} size={19} color={colors.navy} /></View>
        <View style={{ flex: 1 }}><Text style={{ color: colors.text, fontSize: 13, fontWeight: "800" }}>{item.name}</Text><Text style={{ color: colors.muted, fontSize: 11, marginTop: 3 }}>{item.category} · {item.date}</Text></View>
        <Text style={{ color: item.positive ? colors.green : colors.text, fontSize: 13, fontWeight: "800" }}>{item.amount}</Text>
      </Pressable>)}
    </Card>
    <Text style={{ color: colors.muted, fontSize: 10, textAlign: "center", marginTop: 22 }}>SpendWise portfolio demo · Sample figures for demonstration · No live bank integration</Text>
  </Content></ScrollView></Page>;
}
