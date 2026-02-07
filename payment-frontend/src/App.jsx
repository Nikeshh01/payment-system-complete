import React, { useState } from 'react';
import axios from 'axios';
import { CreditCard, Lock, ShieldCheck, Zap } from 'lucide-react';

function App() {
  const [loading, setLoading] = useState(false);

  // Payment function
  const handlePayment = async () => {
    setLoading(true);
    try {
      // 1. Backend se Payment Link mangwana
      const response = await axios.post('http://localhost:8082/api/v1/processing/buy', {
        name: "Premium Full Stack Course",
        amount: 9900, // ₹99.00
        quantity: 1,
        currency: "INR"
      });

      // 2. Link milne par wahan redirect karna
      if (response.data && response.data.paymentUrl) {
        window.location.href = response.data.paymentUrl;
      }
      
    } catch (error) {
      console.error("Payment Error:", error);
      alert("Payment Failed! Check Console.");
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-[#0f172a] flex items-center justify-center p-4">
      {/* Main Card */}
      <div className="bg-slate-800/50 backdrop-blur-xl border border-slate-700 rounded-3xl p-8 max-w-md w-full shadow-2xl relative overflow-hidden">
        
        {/* Glow Effect */}
        <div className="absolute top-0 right-0 w-32 h-32 bg-purple-500/20 rounded-full blur-3xl -mr-10 -mt-10"></div>
        <div className="absolute bottom-0 left-0 w-32 h-32 bg-blue-500/20 rounded-full blur-3xl -ml-10 -mb-10"></div>

        {/* Content */}
        <div className="relative z-10 text-center">
          <div className="inline-flex items-center justify-center p-3 bg-gradient-to-br from-blue-500 to-purple-600 rounded-2xl mb-6 shadow-lg shadow-blue-500/20">
            <Zap className="w-8 h-8 text-white" fill="currentColor" />
          </div>

          <h1 className="text-3xl font-bold text-white mb-2 tracking-tight">
            Master Full Stack
          </h1>
          <p className="text-slate-400 mb-8">
            Unlock the complete Java + React Microservices mastery course today.
          </p>

          {/* Pricing Box */}
          <div className="bg-slate-900/50 rounded-2xl p-6 border border-slate-700/50 mb-8">
            <div className="flex justify-between items-center mb-2">
              <span className="text-slate-400">Total Amount</span>
              <span className="text-2xl font-bold text-white">₹99.00</span>
            </div>
            <div className="flex items-center gap-2 text-xs text-green-400 bg-green-400/10 w-fit px-2 py-1 rounded-full">
              <ShieldCheck size={12} />
              Secure SSL Encryption
            </div>
          </div>

          {/* Pay Button */}
          <button
            onClick={handlePayment}
            disabled={loading}
            className="w-full group relative bg-gradient-to-r from-blue-600 to-purple-600 hover:from-blue-500 hover:to-purple-500 text-white font-bold py-4 rounded-xl transition-all duration-200 transform hover:scale-[1.02] active:scale-[0.98] disabled:opacity-70 disabled:cursor-not-allowed shadow-lg shadow-blue-600/20"
          >
            <div className="flex items-center justify-center gap-2">
              {loading ? (
                <div className="w-5 h-5 border-2 border-white/30 border-t-white rounded-full animate-spin" />
              ) : (
                <>
                  <CreditCard size={20} />
                  <span>Pay Now securely</span>
                </>
              )}
            </div>
          </button>

          {/* Footer */}
          <div className="mt-6 flex justify-center items-center gap-4 text-slate-500 text-xs">
            <div className="flex items-center gap-1">
              <Lock size={12} />
              <span>Stripe Processing</span>
            </div>
            <span>|</span>
            <span>256-bit Secured</span>
          </div>
        </div>
      </div>
    </div>
  );
}

export default App;