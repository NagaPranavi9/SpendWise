import React from "react";
import { ScrollView, View } from "react-native";
import { useRouter } from "expo-router";
import { Page, Content, Heading, ActionCard } from "./components";
export default function MoreScreen(){const router=useRouter();return <Page><ScrollView><Content>
 <Heading title="More" subtitle="Manage the tools and settings behind your finances."/>
 <View style={{gap:11}}>
  <ActionCard icon="business-outline" title="Connected accounts" description="View linked demo bank accounts and connection status." onPress={()=>router.push("/accounts" as any)}/>
  <ActionCard icon="wallet-outline" title="Budgets" description="Set monthly limits and track category spending." onPress={()=>router.push("/budgets" as any)} tint="#E8F8F1"/>
  <ActionCard icon="repeat-outline" title="Recurring payments" description="Keep track of subscriptions and regular bills." onPress={()=>router.push("/recurring" as any)} tint="#F1EDFA"/>
  <ActionCard icon="document-text-outline" title="Import statement" description="Bring transactions in using a sample CSV statement." onPress={()=>router.push("/import" as any)} tint="#FFF3E8"/>
  <ActionCard icon="settings-outline" title="Settings & profile" description="Manage your demo profile and app preferences." onPress={()=>router.push("/settings" as any)} tint="#EEF2F7"/>
 </View>
 </Content></ScrollView></Page>}
