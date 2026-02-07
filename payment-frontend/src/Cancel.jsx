import React from 'react';
import { XCircle, RefreshCcw } from 'lucide-react';

function Cancel() {
  return (
    <div className="min-h-screen bg-[#0f172a] flex items-center justify-center p-4">
      <div className="bg-slate-800/50 backdrop-blur-xl border border-red-500/30 rounded-3xl p-8 max-w-md w-full text-center shadow-2xl">
        
        <div className="inline-flex items-center justify-center p-4 bg-red-500/10 rounded-full mb-6 text-red-400">
          <XCircle className="w-16 h-16" />
        </div>

        <h1 className="text-3xl font-bold text-white mb-2">Payment Cancelled</h1>
        <p className="text-slate-400 mb-8">
          You cancelled the payment process. No money was deducted.
        </p>

        <a 
          href="/" 
          className="inline-flex items-center gap-2 bg-slate-700 hover:bg-slate-600 text-white font-bold py-3 px-8 rounded-xl transition-all duration-200"
        >
          <RefreshCcw size={20} />
          <span>Try Again</span>
        </a>
      </div>
    </div>
  );
}

export default Cancel;