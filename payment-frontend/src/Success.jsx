import React from 'react';
import { CheckCircle, Home } from 'lucide-react';

function Success() {
  return (
    <div className="min-h-screen bg-[#0f172a] flex items-center justify-center p-4">
      <div className="bg-slate-800/50 backdrop-blur-xl border border-green-500/30 rounded-3xl p-8 max-w-md w-full text-center shadow-2xl relative overflow-hidden">
        
        {/* Background Glow */}
        <div className="absolute top-0 left-1/2 -translate-x-1/2 w-32 h-32 bg-green-500/20 rounded-full blur-3xl -mt-10"></div>

        {/* Icon */}
        <div className="relative z-10 inline-flex items-center justify-center p-4 bg-green-500/10 rounded-full mb-6 text-green-400">
          <CheckCircle className="w-16 h-16 animate-bounce" />
        </div>

        <h1 className="text-3xl font-bold text-white mb-2">Payment Successful!</h1>
        <p className="text-slate-400 mb-8">
          Thank you for your purchase. Your order has been confirmed.
        </p>

        {/* Button */}
        <a 
          href="/" 
          className="inline-flex items-center gap-2 bg-green-600 hover:bg-green-500 text-white font-bold py-3 px-8 rounded-xl transition-all duration-200"
        >
          <Home size={20} />
          <span>Back to Home</span>
        </a>
      </div>
    </div>
  );
}

export default Success;